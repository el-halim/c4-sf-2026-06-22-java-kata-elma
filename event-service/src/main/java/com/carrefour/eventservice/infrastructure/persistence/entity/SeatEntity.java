package com.carrefour.eventservice.infrastructure.persistence.entity;

import com.carrefour.eventservice.domain.model.SeatStatus;
import jakarta.persistence.*;
import lombok.Setter;

@Entity
@Table(name = "seats")
@Setter
public class SeatEntity {

    @Id @GeneratedValue
    private Long id;
    private String seatNumber;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private EventEntity event;
}
