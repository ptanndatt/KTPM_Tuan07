package com.movieticket.paymentservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingCreatedEvent {

    private String eventType;
    private Long bookingId;
    private Long userId;
    private Long movieId;
    private String movieName;
    private java.util.List<String> seats;
    private Double totalAmount;
    private String status;
    private String createdAt;

}
