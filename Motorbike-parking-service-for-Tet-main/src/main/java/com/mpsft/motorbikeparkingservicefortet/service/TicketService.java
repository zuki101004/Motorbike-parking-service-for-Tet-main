package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.entity.Ticket;
import java.util.List;
import java.util.Optional;

public interface TicketService {
    List<Ticket> findAll();
    Optional<Ticket> findById(Integer id);
    Ticket save(Ticket ticket);
    void deleteById(Integer id);
}
