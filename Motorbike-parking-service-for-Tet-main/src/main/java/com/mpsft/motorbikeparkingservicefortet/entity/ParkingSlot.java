package com.mpsft.motorbikeparkingservicefortet.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "parking_slot")
public class ParkingSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "lot_id")
    private ParkingLot parkingLot;

    @Column(name = "slot_code")
    private String slotCode;

    @Column(name = "category")
    private String category;

    @Column(name = "is_active")
    private boolean isActive;

    @OneToMany(mappedBy = "parkingSlot", cascade = CascadeType.ALL)
    private List<Booking> bookings;

    // Constructors
    public ParkingSlot() {}

    public ParkingSlot(String slotCode, String category, boolean isActive) {
        this.slotCode = slotCode;
        this.category = category;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public ParkingLot getParkingLot() { return parkingLot; }
    public void setParkingLot(ParkingLot parkingLot) { this.parkingLot = parkingLot; }

    public String getSlotCode() { return slotCode; }
    public void setSlotCode(String slotCode) { this.slotCode = slotCode; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
}
