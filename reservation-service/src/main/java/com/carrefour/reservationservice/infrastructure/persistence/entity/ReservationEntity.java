package com.carrefour.reservationservice.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Getter
@Setter
public class ReservationEntity {
    @Id
    @GeneratedValue
    private Long id;
    private Long eventId;
    private Long seatId;
    private Long userId;
    private String status;
    private LocalDateTime reservationDate;

}
