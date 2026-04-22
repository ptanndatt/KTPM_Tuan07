package com.movieticket.bookingservice.consumer;

import com.movieticket.bookingservice.config.RabbitConfig;
import com.movieticket.bookingservice.event.BookingFailedEvent;
import com.movieticket.bookingservice.event.PaymentCompletedEvent;
import com.movieticket.bookingservice.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingEventConsumer {
    private final BookingService bookingService;

    @RabbitListener(queues = RabbitConfig.BOOKING_PAYMENT_COMPLETED_QUEUE)
    public void handlePaymentCompleted(PaymentCompletedEvent event) {
        bookingService.updateStatusSuccess(event.getBookingId());
    }

    @RabbitListener(queues = RabbitConfig.BOOKING_BOOKING_FAILED_QUEUE)
    public void handleBookingFailed(BookingFailedEvent event) {
        bookingService.updateStatusFailed(event.getBookingId());
    }
}
