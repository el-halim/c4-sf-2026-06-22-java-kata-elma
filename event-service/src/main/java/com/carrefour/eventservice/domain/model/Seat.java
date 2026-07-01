package com.carrefour.eventservice.domain.model;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seat {
    private Long id;
    private String seatNumber;
    private boolean reserved;

    public Seat(Long id, String seatNumber, boolean reserved) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.reserved = reserved;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void reserve() {
        if (reserved) throw new IllegalStateException("Seat already reserved");
        this.reserved = true;
    }

    public void release() {
        this.reserved = false;
    }
}

