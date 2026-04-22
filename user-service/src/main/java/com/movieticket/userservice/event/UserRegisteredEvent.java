package com.movieticket.userservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisteredEvent {
    private String eventType;
    private Long userId;
    private String username;
    private String email;
    private String createdAt;
}
