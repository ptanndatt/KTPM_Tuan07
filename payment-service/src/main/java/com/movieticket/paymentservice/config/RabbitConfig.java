package com.movieticket.paymentservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "movie.exchange";

    public static final String BOOKING_CREATED_QUEUE = "booking.created.queue";
    public static final String BOOKING_CREATED_KEY = "booking.created";

    public static final String BOOKING_PAYMENT_COMPLETED_QUEUE = "booking.payment.completed.queue";
    public static final String NOTIFICATION_PAYMENT_COMPLETED_QUEUE = "notification.payment.completed.queue";
    public static final String PAYMENT_COMPLETED_KEY = "payment.completed";

    public static final String BOOKING_BOOKING_FAILED_QUEUE = "booking.booking.failed.queue";
    public static final String NOTIFICATION_BOOKING_FAILED_QUEUE = "notification.booking.failed.queue";
    public static final String BOOKING_FAILED_KEY = "booking.failed";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue bookingCreatedQueue() {
        return new Queue(BOOKING_CREATED_QUEUE);
    }

    @Bean
    public Queue bookingPaymentCompletedQueue() {
        return new Queue(BOOKING_PAYMENT_COMPLETED_QUEUE);
    }

    @Bean
    public Queue notificationPaymentCompletedQueue() {
        return new Queue(NOTIFICATION_PAYMENT_COMPLETED_QUEUE);
    }

    @Bean
    public Queue bookingBookingFailedQueue() {
        return new Queue(BOOKING_BOOKING_FAILED_QUEUE);
    }

    @Bean
    public Queue notificationBookingFailedQueue() {
        return new Queue(NOTIFICATION_BOOKING_FAILED_QUEUE);
    }

    @Bean
    public Binding bookingCreatedBinding() {
        return BindingBuilder.bind(bookingCreatedQueue()).to(exchange()).with(BOOKING_CREATED_KEY);
    }

    @Bean
    public Binding bookingPaymentCompletedBinding() {
        return BindingBuilder.bind(bookingPaymentCompletedQueue()).to(exchange()).with(PAYMENT_COMPLETED_KEY);
    }

    @Bean
    public Binding notificationPaymentCompletedBinding() {
        return BindingBuilder.bind(notificationPaymentCompletedQueue()).to(exchange()).with(PAYMENT_COMPLETED_KEY);
    }

    @Bean
    public Binding bookingFailedBinding() {
        return BindingBuilder.bind(bookingBookingFailedQueue()).to(exchange()).with(BOOKING_FAILED_KEY);
    }

    @Bean
    public Binding notificationBookingFailedBinding() {
        return BindingBuilder.bind(notificationBookingFailedQueue()).to(exchange()).with(BOOKING_FAILED_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
