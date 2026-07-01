package com.carrefour.eventservice.api.dto;

public record SeatDTO(
        Long id,
        String seatNumber,
        boolean reserved
) {}
