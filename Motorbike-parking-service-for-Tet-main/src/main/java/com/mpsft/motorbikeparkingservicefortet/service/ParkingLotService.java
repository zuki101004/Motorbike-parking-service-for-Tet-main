package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.entity.ParkingLot;
import java.util.List;
import java.util.Optional;

public interface ParkingLotService {
    List<ParkingLot> findAll();
    Optional<ParkingLot> findById(Integer id);
    ParkingLot save(ParkingLot parkingLot);
    void deleteById(Integer id);
}
