package com.mpsft.motorbikeparkingservicefortet.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "price_policy_id")
    private PricePolicy pricePolicy;

    @Column(name = "ticket_type")
    private String ticketType;

    @Column(name = "qr_code")
    private String qrCode;

    @Column(name = "actual_in")
    private LocalDateTime actualIn;

    @Column(name = "actual_out")
    private LocalDateTime actualOut;

    @Column(name = "ticket_status")
    private String ticketStatus;

    @OneToOne(mappedBy = "ticket", cascade = CascadeType.ALL)
    private Payment payment;

    // Constructors
    public Ticket() {}

    public Ticket(Booking booking, PricePolicy pricePolicy, String ticketType, String qrCode, LocalDateTime actualIn, LocalDateTime actualOut, String ticketStatus) {
        this.booking = booking;
        this.pricePolicy = pricePolicy;
        this.ticketType = ticketType;
        this.qrCode = qrCode;
        this.actualIn = actualIn;
        this.actualOut = actualOut;
        this.ticketStatus = ticketStatus;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public PricePolicy getPricePolicy() { return pricePolicy; }
    public void setPricePolicy(PricePolicy pricePolicy) { this.pricePolicy = pricePolicy; }

    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }

    public String getQrCode() { return qrCode; }
    public void setQrCode(String qrCode) { this.qrCode = qrCode; }

    public LocalDateTime getActualIn() { return actualIn; }
    public void setActualIn(LocalDateTime actualIn) { this.actualIn = actualIn; }

    public LocalDateTime getActualOut() { return actualOut; }
    public void setActualOut(LocalDateTime actualOut) { this.actualOut = actualOut; }

    public String getTicketStatus() { return ticketStatus; }
    public void setTicketStatus(String ticketStatus) { this.ticketStatus = ticketStatus; }

    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
}
