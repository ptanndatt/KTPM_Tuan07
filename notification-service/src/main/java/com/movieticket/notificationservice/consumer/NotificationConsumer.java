package com.movieticket.notificationservice.consumer;

import com.movieticket.notificationservice.config.RabbitConfig;
import com.movieticket.notificationservice.event.BookingFailedEvent;
import com.movieticket.notificationservice.event.PaymentCompletedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @RabbitListener(queues = RabbitConfig.NOTIFICATION_PAYMENT_COMPLETED_QUEUE)
    public void handlePaymentCompleted(PaymentCompletedEvent event) {
        System.out.println("[NotificationService] User " + event.getUserId() +
                " đã đặt đơn #" + event.getBookingId() + " thành công");
    }

    @RabbitListener(queues = RabbitConfig.NOTIFICATION_BOOKING_FAILED_QUEUE)
    public void handleBookingFailed(BookingFailedEvent event) {
        System.out.println("[NotificationService] Booking #" + event.getBookingId() +
                " thất bại: " + event.getReason());
    }
}
