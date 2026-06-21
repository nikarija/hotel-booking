package com.hotel.booking.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;
    private String customerName;
    private String status = "CONFIRMED";

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
}