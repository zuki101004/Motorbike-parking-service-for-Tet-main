package com.mpsft.motorbikeparkingservicefortet.repository;

import com.mpsft.motorbikeparkingservicefortet.entity.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Integer> {
    // 1. Tìm theo mã ô đỗ (Ví dụ: "A-01")
    Optional<ParkingSlot> findBySlotCode(String slotCode);

    // 2. Tìm 1 ô đỗ CÒN TRỐNG bất kỳ (Câu query lồng nhau)
    // Giải thích: Lấy ô đỗ đang Active, và ID của nó không nằm trong các Booking đang có Ticket chưa Check-out
    @Query("SELECT s FROM ParkingSlot s WHERE s.isActive = true " +
            "AND s.id NOT IN (" +
            "    SELECT b.parkingSlot.id FROM Booking b JOIN b.ticket t " +
            "    WHERE t.actualOut IS NULL" +
            ")")
    List<ParkingSlot> findAllAvailableSlots();
}
