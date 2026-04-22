package com.movieticket.bookingservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long movieId;
    @NotNull
    private String movieName;
    @NotEmpty
    private List<String> seats;
    @NotNull
    private Double totalAmount;
}
