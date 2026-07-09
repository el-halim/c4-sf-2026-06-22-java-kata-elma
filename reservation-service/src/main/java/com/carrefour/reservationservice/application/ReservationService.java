package com.carrefour.reservationservice.application;

import com.carrefour.reservationservice.api.dto.ReservationDTO;
import com.carrefour.reservationservice.domain.model.Reservation;
import com.carrefour.reservationservice.domain.repository.ReservationRepository;
import com.carrefour.reservationservice.infrastructure.persistence.mapper.ReservationMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                              ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
    }

    public ReservationDTO createReservation(ReservationDTO dto) {
        Reservation reservation = reservationMapper.toDomain(dto);
        Reservation saved = reservationRepository.save(reservation);
        return reservationMapper.toDto(saved);
    }

    public ReservationDTO getReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));
        return reservationMapper.toDto(reservation);
    }

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }

    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));
        reservation.cancel();
        reservationRepository.save(reservation);
    }
}
