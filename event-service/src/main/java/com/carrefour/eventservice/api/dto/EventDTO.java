package com.carrefour.eventservice.api.dto;

public record EventDTO(
        Long id,
        String title,
        String location,
        String date,
        Integer availableSeats
) {}
