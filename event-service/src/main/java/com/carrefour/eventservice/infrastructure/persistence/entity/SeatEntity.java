package com.carrefour.eventservice.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class SeatEntity {

    @Id @GeneratedValue
    private Long id;
    private String seatNumber;
    private boolean reserved;

    @ManyToOne(fetch = FetchType.LAZY)
    private EventEntity event;
}
