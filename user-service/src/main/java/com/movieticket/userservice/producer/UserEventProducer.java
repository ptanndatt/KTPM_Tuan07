package com.movieticket.userservice.producer;

import com.movieticket.userservice.config.RabbitConfig;
import com.movieticket.userservice.event.UserRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserEventProducer {
    private final RabbitTemplate rabbitTemplate;

    public void publishUserRegistered(UserRegisteredEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.USER_REGISTERED_KEY, event);
        System.out.println("[UserService] Published USER_REGISTERED for userId=" + event.getUserId());
    }
}
