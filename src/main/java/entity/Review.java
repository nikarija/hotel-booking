package com.hotel.booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String authorName;
    private int rating;
    private String comment;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;
}