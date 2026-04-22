package com.movieticket.bookingservice.service;

import com.movieticket.bookingservice.dto.BookingRequest;
import com.movieticket.bookingservice.entity.Booking;
import com.movieticket.bookingservice.event.BookingCreatedEvent;
import com.movieticket.bookingservice.producer.BookingEventProducer;
import com.movieticket.bookingservice.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingEventProducer bookingEventProducer;

    public Booking createBooking(BookingRequest request) {
        Booking saved = bookingRepository.save(Booking.builder()
                .userId(request.getUserId())
                .movieId(request.getMovieId())
                .movieName(request.getMovieName())
                .seats(String.join(",", request.getSeats()))
                .totalAmount(request.getTotalAmount())
                .status("PENDING_PAYMENT")
                .build());

        BookingCreatedEvent event = new BookingCreatedEvent(
                "BOOKING_CREATED",
                saved.getId(),
                saved.getUserId(),
                saved.getMovieId(),
                saved.getMovieName(),
                request.getSeats(),
                saved.getTotalAmount(),
                saved.getStatus(),
                LocalDateTime.now().toString()
        );

        bookingEventProducer.publishBookingCreated(event);
        return saved;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public void updateStatusSuccess(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);
        System.out.println("[BookingService] Updated booking #" + bookingId + " -> CONFIRMED");
    }

    public void updateStatusFailed(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus("FAILED");
        bookingRepository.save(booking);
        System.out.println("[BookingService] Updated booking #" + bookingId + " -> FAILED");
    }
}
