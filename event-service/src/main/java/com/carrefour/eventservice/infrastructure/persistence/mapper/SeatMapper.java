package com.carrefour.eventservice.infrastructure.persistence.mapper;

import com.carrefour.eventservice.api.dto.SeatDTO;
import com.carrefour.eventservice.domain.model.Seat;
import com.carrefour.eventservice.domain.model.SeatStatus;
import com.carrefour.eventservice.infrastructure.persistence.entity.SeatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SeatMapper {
    @Mapping(target = "status", expression = "java(seat.getStatus().name())")
    SeatDTO toDto(Seat seat);
    @Mapping(target = "status", source = "status")
    Seat toDomain(SeatDTO dto);

    SeatEntity toEntity(Seat seat);
    Seat toDomain(SeatEntity entity);

    default SeatStatus mapStatus(String status) {
        return SeatStatus.valueOf(status.toUpperCase());
    }
}
