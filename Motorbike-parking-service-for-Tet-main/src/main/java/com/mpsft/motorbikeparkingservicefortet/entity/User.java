    package com.mpsft.motorbikeparkingservicefortet.entity;

    import jakarta.persistence.*;
    import java.util.List;

    @Entity
    @Table(name = "users")
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private int id;

        @Column(name = "full_name")
        private String fullName;

        @Column(name = "email")
        private String email;

        @Column(name = "phone_number")
        private String phoneNumber;

        @Column(name = "password_hash")
        private String passwordHash;

        @Column(name = "role")
        private String role;

        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
        private List<Vehicle> vehicles;

        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
        private List<Booking> bookings;

        // Constructors
        public User() {}

        public User(String fullName, String email, String phoneNumber, String passwordHash, String role) {
            this.fullName = fullName;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.passwordHash = passwordHash;
            this.role = role;
        }

        // Getters and Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public String getPasswordHash() { return passwordHash; }
        public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

        public List<Vehicle> getVehicles() { return vehicles; }
        public void setVehicles(List<Vehicle> vehicles) { this.vehicles = vehicles; }

        public List<Booking> getBookings() { return bookings; }
        public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    }
