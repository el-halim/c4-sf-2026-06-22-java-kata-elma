package com.carrefour.eventservice.infrastructure.persistence.repository;

import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.domain.repository.EventRepository;
import com.carrefour.eventservice.infrastructure.persistence.entity.EventEntity;
import com.carrefour.eventservice.infrastructure.persistence.entity.SeatEntity;
import com.carrefour.eventservice.infrastructure.persistence.mapper.EventMapper;
import com.carrefour.eventservice.infrastructure.persistence.mapper.SeatMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaEventRepositoryAdapter implements EventRepository {
    private final JpaEventRepository jpaEventRepository;
    private final EventMapper eventMapper;
    private final SeatMapper seatMapper;

    public JpaEventRepositoryAdapter(JpaEventRepository jpaEventRepository, EventMapper eventMapper, SeatMapper seatMapper) {
        this.jpaEventRepository = jpaEventRepository;
        this.eventMapper = eventMapper;
        this.seatMapper = seatMapper;
    }

    @Override
    public Event save(Event event) {
        EventEntity entity = eventMapper.toEntity(event);
        entity.getSeats().forEach(seatEntity -> seatEntity.setEvent(entity));
        EventEntity saved = jpaEventRepository.save(entity);
        return eventMapper.toDomain(saved);
    }

    @Override
    public Optional<Event> findById(Long id) {
        return jpaEventRepository.findById(id).map(eventMapper::toDomain);
    }

    @Override
    public List<Event> findAll() {
        return jpaEventRepository.findAll().stream()
                .map(eventMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaEventRepository.deleteById(id);
    }
}
