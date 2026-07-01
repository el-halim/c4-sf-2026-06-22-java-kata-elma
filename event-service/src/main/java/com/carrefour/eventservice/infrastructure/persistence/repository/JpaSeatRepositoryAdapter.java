package com.carrefour.eventservice.infrastructure.persistence.repository;

import com.carrefour.eventservice.domain.model.Seat;
import com.carrefour.eventservice.domain.repository.SeatRepository;
import com.carrefour.eventservice.infrastructure.persistence.entity.SeatEntity;
import com.carrefour.eventservice.infrastructure.persistence.mapper.SeatMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaSeatRepositoryAdapter implements SeatRepository {
    private final JpaSeatRepository jpaSeatRepository;
    private final SeatMapper seatMapper;

    public JpaSeatRepositoryAdapter(JpaSeatRepository jpaSeatRepository, SeatMapper seatMapper) {
        this.jpaSeatRepository = jpaSeatRepository;
        this.seatMapper = seatMapper;
    }

    @Override
    public Seat save(Seat seat) {
        SeatEntity entity = seatMapper.toEntity(seat);
        SeatEntity saved = jpaSeatRepository.save(entity);
        return seatMapper.toDomain(saved);
    }

    @Override
    public Optional<Seat> findById(Long id) {
        return jpaSeatRepository.findById(id).map(seatMapper::toDomain);
    }
}
