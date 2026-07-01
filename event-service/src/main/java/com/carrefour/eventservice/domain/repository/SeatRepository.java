package com.carrefour.eventservice.domain.repository;

import com.carrefour.eventservice.domain.model.Seat;

import java.util.Optional;

public interface SeatRepository {
    Seat save(Seat seat);
    Optional<Seat> findById(Long id);
}
