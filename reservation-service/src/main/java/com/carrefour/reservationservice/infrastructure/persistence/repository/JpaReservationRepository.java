package com.carrefour.reservationservice.infrastructure.persistence.repository;

import com.carrefour.reservationservice.infrastructure.persistence.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaReservationRepository extends JpaRepository<ReservationEntity, Long> {
}
