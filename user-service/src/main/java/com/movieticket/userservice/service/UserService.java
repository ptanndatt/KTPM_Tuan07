package com.movieticket.userservice.service;

import com.movieticket.userservice.dto.AuthResponse;
import com.movieticket.userservice.dto.LoginRequest;
import com.movieticket.userservice.dto.RegisterRequest;
import com.movieticket.userservice.entity.User;
import com.movieticket.userservice.event.UserRegisteredEvent;
import com.movieticket.userservice.producer.UserEventProducer;
import com.movieticket.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserEventProducer userEventProducer;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        User saved = userRepository.save(User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .build());

        UserRegisteredEvent event = new UserRegisteredEvent(
                "USER_REGISTERED",
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                LocalDateTime.now().toString()
        );
        userEventProducer.publishUserRegistered(event);

        return new AuthResponse("Register successful", saved.getId(), saved.getUsername());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return new AuthResponse("Login successful", user.getId(), user.getUsername());
    }
}
