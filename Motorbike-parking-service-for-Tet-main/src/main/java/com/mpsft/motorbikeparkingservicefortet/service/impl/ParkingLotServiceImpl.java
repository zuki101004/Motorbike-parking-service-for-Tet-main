package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.ParkingLot;
import com.mpsft.motorbikeparkingservicefortet.repository.ParkingLotRepository;
import com.mpsft.motorbikeparkingservicefortet.service.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ParkingLotServiceImpl implements ParkingLotService {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    @Override
    public List<ParkingLot> findAll() {
        return parkingLotRepository.findAll();
    }

    @Override
    public Optional<ParkingLot> findById(Integer id) {
        return parkingLotRepository.findById(id);
    }

    @Override
    public ParkingLot save(ParkingLot parkingLot) {
        return parkingLotRepository.save(parkingLot);
    }

    @Override
    public void deleteById(Integer id) {
        parkingLotRepository.deleteById(id);
    }
}
