package com.carrefour.eventservice.infrastructure.persistence.repository;

import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.domain.repository.EventRepository;
import com.carrefour.eventservice.infrastructure.persistence.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaEventRepository extends JpaRepository<EventEntity, Long> {
}
