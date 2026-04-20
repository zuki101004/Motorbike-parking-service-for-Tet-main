package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.Booking;
import com.mpsft.motorbikeparkingservicefortet.repository.BookingRepository;
import com.mpsft.motorbikeparkingservicefortet.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    @Override
    public Optional<Booking> findById(Integer id) {
        return bookingRepository.findById(id);
    }

    @Override
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public void deleteById(Integer id) {
        bookingRepository.deleteById(id);
    }
}
