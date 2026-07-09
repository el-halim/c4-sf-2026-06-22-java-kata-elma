package com.carrefour.eventservice.infrastructure.persistence.entity;

import jakarta.persistence.*;

import lombok.*;


import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
@Getter
@Setter
public class EventEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String location;
    private String date;
    private Integer availableSeats;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<SeatEntity> seats = new HashSet<>();
}
