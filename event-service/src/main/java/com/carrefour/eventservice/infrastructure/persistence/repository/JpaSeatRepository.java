package com.carrefour.eventservice.infrastructure.persistence.repository;

import com.carrefour.eventservice.infrastructure.persistence.entity.SeatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaSeatRepository extends JpaRepository<SeatEntity, Long> {
}
