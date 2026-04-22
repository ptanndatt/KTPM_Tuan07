package com.movieticket.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingFailedEvent {

    private String eventType;
    private Long bookingId;
    private Long userId;
    private String paymentStatus;
    private String reason;
    private String failedAt;

}
