package com.carrefour.reservationservice.api.dto;

import java.time.LocalDateTime;

public record ReservationDTO(Long id, Long eventId, Long seatId, Long userId,
                             String status, LocalDateTime reservationDate) {}
