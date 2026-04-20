package com.mpsft.motorbikeparkingservicefortet.repository;

import com.mpsft.motorbikeparkingservicefortet.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    // Tìm xe dựa trên biển số xe (licensePlate)
    Optional<Vehicle> findByLicensePlate(String licensePlate);
}
