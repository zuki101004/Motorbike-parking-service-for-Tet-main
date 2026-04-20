package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.entity.ParkingSlot;
import com.mpsft.motorbikeparkingservicefortet.entity.Ticket;

import java.util.List;
import java.util.Optional;

public interface ParkingSlotService {
    Ticket checkIn(String licensePlate);
    Ticket checkOut(String licensePlate);
}
