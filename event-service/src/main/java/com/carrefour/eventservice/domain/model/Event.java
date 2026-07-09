package com.carrefour.eventservice.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class Event {
    private Long id;
    private String title;
    private String location;
    private String date;
    private Integer availableSeats;
    private Set<Seat> seats = new HashSet<>();

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

//    public boolean hasAvailableSeats() {
//        return seats.stream().anyMatch(seat -> seat.getStatus().equals(SeatStatus.AVAILABLE));
//    }
    public boolean hasAvailableSeats() {
        return seats.stream()
                .anyMatch(seat -> SeatStatus.AVAILABLE.equals(seat.getStatus()));
    }
}