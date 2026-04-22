package com.movieticket.paymentservice.producer;

import com.movieticket.paymentservice.config.RabbitConfig;
import com.movieticket.paymentservice.event.BookingFailedEvent;
import com.movieticket.paymentservice.event.PaymentCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentEventProducer {
    private final RabbitTemplate rabbitTemplate;

    public void publishPaymentCompleted(PaymentCompletedEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.PAYMENT_COMPLETED_KEY, event);
        System.out.println("[PaymentService] Published PAYMENT_COMPLETED for bookingId=" + event.getBookingId());
    }

    public void publishBookingFailed(BookingFailedEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.BOOKING_FAILED_KEY, event);
        System.out.println("[PaymentService] Published BOOKING_FAILED for bookingId=" + event.getBookingId());
    }
}
