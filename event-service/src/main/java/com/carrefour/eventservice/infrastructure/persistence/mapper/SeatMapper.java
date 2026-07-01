package com.carrefour.eventservice.infrastructure.persistence.mapper;

import com.carrefour.eventservice.api.dto.SeatDTO;
import com.carrefour.eventservice.domain.model.Seat;
import com.carrefour.eventservice.infrastructure.persistence.entity.SeatEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SeatMapper {
    SeatDTO toDto(Seat seat);
    Seat toDomain(SeatDTO dto);

    SeatEntity toEntity(Seat seat);
    Seat toDomain(SeatEntity entity);
}
