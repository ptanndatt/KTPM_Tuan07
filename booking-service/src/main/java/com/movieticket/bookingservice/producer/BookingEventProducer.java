package com.movieticket.bookingservice.producer;

import com.movieticket.bookingservice.config.RabbitConfig;
import com.movieticket.bookingservice.event.BookingCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingEventProducer {
    private final RabbitTemplate rabbitTemplate;

    public void publishBookingCreated(BookingCreatedEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.BOOKING_CREATED_KEY, event);
        System.out.println("[BookingService] Published BOOKING_CREATED for bookingId=" + event.getBookingId());
    }
}
