package com.movieticket.paymentservice.consumer;

import com.movieticket.paymentservice.config.RabbitConfig;
import com.movieticket.paymentservice.event.BookingCreatedEvent;
import com.movieticket.paymentservice.event.BookingFailedEvent;
import com.movieticket.paymentservice.event.PaymentCompletedEvent;
import com.movieticket.paymentservice.producer.PaymentEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class PaymentConsumer {
    private final PaymentEventProducer paymentEventProducer;
    private final Random random = new Random();

    @RabbitListener(queues = RabbitConfig.BOOKING_CREATED_QUEUE)
    public void handleBookingCreated(BookingCreatedEvent event) {
        System.out.println("[PaymentService] Consumed BOOKING_CREATED for bookingId=" + event.getBookingId());

        boolean success = random.nextBoolean();

        if (success) {
            PaymentCompletedEvent completedEvent = new PaymentCompletedEvent(
                    "PAYMENT_COMPLETED",
                    event.getBookingId(),
                    event.getUserId(),
                    "SUCCESS",
                    LocalDateTime.now().toString()
            );
            paymentEventProducer.publishPaymentCompleted(completedEvent);
        } else {
            BookingFailedEvent failedEvent = new BookingFailedEvent(
                    "BOOKING_FAILED",
                    event.getBookingId(),
                    event.getUserId(),
                    "FAILED",
                    "Payment rejected",
                    LocalDateTime.now().toString()
            );
            paymentEventProducer.publishBookingFailed(failedEvent);
        }
    }
}
