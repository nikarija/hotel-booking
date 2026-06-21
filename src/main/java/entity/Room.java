package com.hotel.booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private String type; // Single, Double, Suite
    private double pricePerNight;
    private boolean isAvailable = true;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;
}