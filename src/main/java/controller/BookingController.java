package com.hotel.booking.controller;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.entity.Hotel;
import com.hotel.booking.entity.Room;
import com.hotel.booking.entity.Review;
import com.hotel.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/hotels")
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return bookingService.createHotel(hotel);
    }

    @GetMapping("/hotels")
    public List<Hotel> getAllHotels() {
        return bookingService.getAllHotels();
    }

    @PostMapping("/hotels/{hotelId}/rooms")
    public Room addRoom(@PathVariable Long hotelId, @RequestBody Room room) {
        return bookingService.createRoom(hotelId, room);
    }

    @PostMapping("/bookings")
    public Booking makeBooking(
            @RequestParam Long roomId,
            @RequestParam String customerName,
            @RequestParam String checkIn,
            @RequestParam String checkOut) {

        LocalDate checkInDate = LocalDate.parse(checkIn);
        LocalDate checkOutDate = LocalDate.parse(checkOut);

        return bookingService.createBooking(roomId, customerName, checkInDate, checkOutDate);
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public Booking cancelBooking(@PathVariable Long bookingId) {
        return bookingService.cancelBooking(bookingId);
    }

    @PostMapping("/hotels/{hotelId}/reviews")
    public Review addReview(@PathVariable Long hotelId, @RequestBody Review review) {
        return bookingService.createReview(hotelId, review);
    }


    @GetMapping("/hotels/{hotelId}/rooms/search")
    public List<Room> searchRooms(
            @PathVariable Long hotelId,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String type) {
        return bookingService.searchRooms(hotelId, maxPrice, type);
    }
}