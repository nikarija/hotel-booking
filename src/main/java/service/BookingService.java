package com.hotel.booking.service;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.entity.Hotel;
import com.hotel.booking.entity.Room;
import com.hotel.booking.entity.Review;
import com.hotel.booking.repository.BookingRepository;
import com.hotel.booking.repository.HotelRepository;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Room createRoom(Long hotelId, Room room) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("სასტუმრო ვერ მოიძებნა!"));
        room.setHotel(hotel);
        return roomRepository.save(room);
    }

    public Booking createBooking(Long roomId, String customerName, LocalDate checkIn, LocalDate checkOut) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("ოთახი ვერ მოიძებნა!"));

        boolean isOccupied = bookingRepository.isRoomOccupied(roomId, checkIn, checkOut);
        if (isOccupied) {
            throw new RuntimeException("ეს ოთახი მითითებულ თარიღებში უკვე დაკავებულია!");
        }

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights <= 0) {
            throw new RuntimeException("გასვლის თარიღი უნდა იყოს შესვლის თარიღზე გვიან!");
        }

        double totalPrice = nights * room.getPricePerNight();

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setCustomerName(customerName);
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setTotalPrice(totalPrice);

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("ჯავშანი ვერ მოიძებნა!"));

        booking.setStatus("CANCELLED");
        return bookingRepository.save(booking);
    }

    public Review createReview(Long hotelId, Review review) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("სასტუმრო ვერ მოიძებნა!"));

        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new RuntimeException("რეიტინგი უნდა იყოს 1-დან 5-მდე!");
        }

        review.setHotel(hotel);
        return reviewRepository.save(review);
    }


    public List<Room> searchRooms(Long hotelId, Double maxPrice, String type) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("სასტუმრო ვერ მოიძებნა!"));

        return hotel.getRooms().stream()
                .filter(room -> room.isAvailable())
                .filter(room -> maxPrice == null || room.getPricePerNight() <= maxPrice)
                .filter(room -> type == null || room.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}