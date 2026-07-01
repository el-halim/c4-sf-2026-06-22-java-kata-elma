package com.carrefour.eventservice.infrastructure.persistence.mapper;

import com.carrefour.eventservice.api.dto.EventDTO;
import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.infrastructure.persistence.entity.EventEntity;
import org.mapstruct.Mapper;

@Mapper
public interface EventMapper {
    EventDTO toDto(Event event);
    Event toDomain(EventDTO dto);

    EventEntity toEntity(Event event);
    Event toDomain(EventEntity entity);
}
