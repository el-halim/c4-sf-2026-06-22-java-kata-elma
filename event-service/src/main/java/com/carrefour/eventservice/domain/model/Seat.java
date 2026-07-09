package com.carrefour.eventservice.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Seat {
    private Long id;
    private String seatNumber;
    private SeatStatus status;

    public void reserve() {
        if (status.equals(SeatStatus.RESERVED)) throw new IllegalStateException("Seat already status");
        if (status.equals(SeatStatus.OCCUPIED)) throw new IllegalStateException("Seat already OCCUPIED");
        this.status = SeatStatus.RESERVED;
    }

    public void release() {
        this.status = SeatStatus.AVAILABLE;
    }
}

