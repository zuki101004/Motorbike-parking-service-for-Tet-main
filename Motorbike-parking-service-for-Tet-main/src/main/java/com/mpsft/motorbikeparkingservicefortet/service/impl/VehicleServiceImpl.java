package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.Booking;
import com.mpsft.motorbikeparkingservicefortet.entity.Vehicle;
import com.mpsft.motorbikeparkingservicefortet.repository.BookingRepository;
import com.mpsft.motorbikeparkingservicefortet.repository.VehicleRepository;
import com.mpsft.motorbikeparkingservicefortet.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private BookingRepository bookingRepository;

    /**
     * Hàm dùng để Admin phê duyệt/gia hạn vé tháng sau khi khách đã đóng tiền
     */
    @Transactional
    public Booking approveMonthlyPass(String licensePlate) {
        // 1. Tìm xe trong hệ thống, nếu chưa có thì báo lỗi
        // (Trước đó nhân viên phải tạo dữ liệu Vehicle cho khách)
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe mang biển số: " + licensePlate));

        LocalDateTime now = LocalDateTime.now();

        // 2. Kiểm tra xem xe này có Booking (vé tháng) nào đang còn hạn không
        Optional<Booking> activeBookingOpt = bookingRepository.findActiveBookingByLicensePlate(licensePlate, now);

        Booking booking;
        if (activeBookingOpt.isPresent()) {
            // Trường hợp 1: Vẫn đang còn hạn -> Cộng dồn thêm 30 ngày vào ngày hết hạn cũ
            booking = activeBookingOpt.get();
            booking.setEndTime(booking.getEndTime().plusDays(30));
        } else {
            // Trường hợp 2: Chưa đăng ký bao giờ hoặc đã hết hạn -> Tạo Booking mới
            booking = new Booking();
            booking.setVehicle(vehicle);
            booking.setUser(vehicle.getUser()); // Lấy User của xe gán luôn cho Booking
            booking.setStartTime(now);
            booking.setEndTime(now.plusDays(30)); // Cấp thời hạn 30 ngày kể từ lúc duyệt

            // Note: Bạn có thể set thêm PricePolicy nếu trong database bạn có gói "Giá vé tháng"
        }

        // 3. Lưu vào Database
        return bookingRepository.save(booking);
    }

    /**
     * Hàm phụ trợ: Thêm mới hoặc cập nhật thông tin xe
     */
    @Transactional
    public Vehicle saveOrUpdateVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
}
