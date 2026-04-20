package com.mpsft.motorbikeparkingservicefortet.repository;

import com.mpsft.motorbikeparkingservicefortet.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    Optional<Ticket> findByQrCodeAndActualOutIsNull(String qrCode);}
