package com.mpsft.motorbikeparkingservicefortet.repository;

import com.mpsft.motorbikeparkingservicefortet.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    @Query("SELECT b FROM Booking b WHERE b.vehicle.licensePlate = :licensePlate " +
            "AND b.startTime <= :now AND b.endTime >= :now")
    Optional<Booking> findActiveBookingByLicensePlate(String licensePlate, java.time.LocalDateTime now);

}
