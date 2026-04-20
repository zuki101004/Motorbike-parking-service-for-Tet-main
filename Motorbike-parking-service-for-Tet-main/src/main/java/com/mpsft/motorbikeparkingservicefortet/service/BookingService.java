package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.entity.Booking;
import java.util.List;
import java.util.Optional;

public interface BookingService {
    List<Booking> findAll();
    Optional<Booking> findById(Integer id);
    Booking save(Booking booking);
    void deleteById(Integer id);
}
