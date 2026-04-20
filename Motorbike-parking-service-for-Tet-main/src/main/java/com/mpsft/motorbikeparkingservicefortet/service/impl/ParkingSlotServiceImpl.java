package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.*;
import com.mpsft.motorbikeparkingservicefortet.repository.*;
import com.mpsft.motorbikeparkingservicefortet.service.ParkingSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ParkingSlotServiceImpl implements ParkingSlotService {

    @Autowired private TicketRepository ticketRepository;
    @Autowired private ParkingSlotRepository parkingSlotRepository;
    @Autowired private BookingRepository bookingRepository;
    @Autowired private PricePolicyRepository pricePolicyRepository;
    @Autowired private VehicleRepository vehicleRepository;
    @Autowired private PaymentRepository paymentRepository; // Thêm repository này

    @Override
    @Transactional
    public Ticket checkIn(String licensePlate) {
        LocalDateTime now = LocalDateTime.now();
        String ticketType = "DAILY";
        Booking booking = null;

        // 1. Kiểm tra xem xe này có Booking vé tháng không
        Optional<Booking> activeBooking = bookingRepository.findActiveBookingByLicensePlate(licensePlate, now);

        if (activeBooking.isPresent()) {
            ticketType = "MONTHLY";
            booking = activeBooking.get();
            // Nếu khách tháng đã có sẵn Booking (đã gán Slot từ trước), ta lấy luôn Slot đó
        } else {
            // Nếu là khách vãng lai (DAILY), tạo Booking mới
            List<ParkingSlot> availableSlots = parkingSlotRepository.findAllAvailableSlots();
            if (availableSlots.isEmpty()) {
                throw new RuntimeException("Bãi xe đã đầy!");
            }
            booking = new Booking();
            booking.setParkingSlot(availableSlots.get(0));
            booking.setStartTime(now);

            // Tìm Vehicle nếu có, không có thì để null
            vehicleRepository.findByLicensePlate(licensePlate).ifPresent(booking::setVehicle);
            bookingRepository.save(booking);
        }

        // 2. Lấy PricePolicy
        PricePolicy policy = pricePolicyRepository.findActivePolicy(now)
                .orElseThrow(() -> new RuntimeException("Chưa cài đặt giá vé!"));

        // 3. Tạo Ticket
        Ticket ticket = new Ticket();
        ticket.setBooking(booking);
        ticket.setPricePolicy(policy);
        ticket.setTicketType(ticketType);
        ticket.setActualIn(now);
        ticket.setTicketStatus("IN_PARKING");
        ticket.setQrCode("QR-" + System.currentTimeMillis());

        return ticketRepository.save(ticket);
    }

    @Override
    @Transactional
    public Ticket checkOut(String qrCode) {
        Ticket ticket = ticketRepository.findByQrCodeAndActualOutIsNull(qrCode)
                .orElseThrow(() -> new RuntimeException("Vé không hợp lệ!"));

        ticket.setActualOut(LocalDateTime.now());

        if ("DAILY".equals(ticket.getTicketType())) {
            BigDecimal baseRate = ticket.getPricePolicy().getBaseRate();
            float multiplier = ticket.getPricePolicy().getMultiplier();

            long minutes = Duration.between(ticket.getActualIn(), ticket.getActualOut()).toMinutes();
            long blocks = (long) Math.ceil((double) minutes / 60);
            if (blocks == 0) blocks = 1;

            BigDecimal finalPrice = baseRate
                    .multiply(BigDecimal.valueOf(multiplier))
                    .multiply(BigDecimal.valueOf(blocks));

            ticket.setTicketStatus("AWAITING_PAYMENT");

            // --- CẬP NHẬT MỚI: Tạo Payment trạng thái PENDING ---
            Payment payment = new Payment();
            payment.setTicket(ticket);
            payment.setAmount(finalPrice);
            payment.setStatus("PENDING"); // Đang chờ khách đưa tiền
            paymentRepository.save(payment);

        } else {
            // Khách tháng thì auto 0 đồng và xong luôn
            ticket.setTicketStatus("COMPLETED");

            Payment payment = new Payment();
            payment.setTicket(ticket);
            payment.setAmount(BigDecimal.ZERO);
            payment.setStatus("COMPLETED");
            payment.setMethod("MONTHLY_PASS");
            payment.setPaidAt(LocalDateTime.now());
            paymentRepository.save(payment);
        }

        return ticketRepository.save(ticket);
    }
}