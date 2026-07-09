package com.carrefour.reservationservice.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Reservation {
    private Long id;
    private Long eventId;
    private Long seatId;
    private Long userId;
    private ReservationStatus status;
    private LocalDateTime reservationDate;

    public void confirm() {
        if (status == ReservationStatus.PENDING) {
            status = ReservationStatus.CONFIRMED;
        } else {
            throw new IllegalStateException("Reservation cannot be confirmed");
        }
    }

    public void cancel() {
        if (status == ReservationStatus.CONFIRMED) {
            status = ReservationStatus.CANCELLED;
        } else {
            throw new IllegalStateException("Reservation cannot be cancelled");
        }
    }
}
