package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.Payment;
import com.mpsft.motorbikeparkingservicefortet.entity.Ticket;
import com.mpsft.motorbikeparkingservicefortet.repository.PaymentRepository;
import com.mpsft.motorbikeparkingservicefortet.repository.TicketRepository;
import com.mpsft.motorbikeparkingservicefortet.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private TicketRepository ticketRepository;

    @Transactional
    public Payment confirmPayment(int ticketId, String paymentMethod) {
        // Tìm Payment đang PENDING của vé này
        Payment payment = paymentRepository.findByTicketIdAndStatus(ticketId, "PENDING")
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giao dịch chờ thanh toán!"));

        // Cập nhật trạng thái Payment
        payment.setStatus("COMPLETED");
        payment.setMethod(paymentMethod); // Ví dụ: "CASH", "BANK_TRANSFER"
        payment.setPaidAt(LocalDateTime.now());

        // Cập nhật trạng thái Ticket
        Ticket ticket = payment.getTicket();
        ticket.setTicketStatus("COMPLETED");
        ticketRepository.save(ticket);

        return paymentRepository.save(payment);
    }
}
