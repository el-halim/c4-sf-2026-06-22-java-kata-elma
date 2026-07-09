package com.carrefour.reservationservice.infrastructure.persistence.repository;

import com.carrefour.reservationservice.domain.model.Reservation;
import com.carrefour.reservationservice.domain.repository.ReservationRepository;
import com.carrefour.reservationservice.infrastructure.persistence.entity.ReservationEntity;
import com.carrefour.reservationservice.infrastructure.persistence.mapper.ReservationMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class JpaReservationRepositoryAdapter implements ReservationRepository {
    private final JpaReservationRepository jpaReservationRepository;
    private final ReservationMapper reservationMapper;

    public JpaReservationRepositoryAdapter(JpaReservationRepository jpaReservationRepository,
                                           ReservationMapper reservationMapper) {
        this.jpaReservationRepository = jpaReservationRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public Reservation save(Reservation reservation) {
        ReservationEntity entity = reservationMapper.toEntity(reservation);
        ReservationEntity saved = jpaReservationRepository.save(entity);
        return reservationMapper.toDomain(saved);
    }

    @Override
    public Optional<Reservation> findById(Long id) {
        return jpaReservationRepository.findById(id).map(reservationMapper::toDomain);
    }

    @Override
    public List<Reservation> findAll() {
        return jpaReservationRepository.findAll().stream()
                .map(reservationMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaReservationRepository.deleteById(id);
    }
}
