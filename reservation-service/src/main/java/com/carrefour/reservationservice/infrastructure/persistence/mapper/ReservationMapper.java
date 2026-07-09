package com.carrefour.reservationservice.infrastructure.persistence.mapper;

import com.carrefour.reservationservice.api.dto.ReservationDTO;
import com.carrefour.reservationservice.domain.model.Reservation;
import com.carrefour.reservationservice.infrastructure.persistence.entity.ReservationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    Reservation toDomain(ReservationEntity entity);
    ReservationEntity toEntity(Reservation reservation);

    ReservationDTO toDto(Reservation reservation);
    Reservation toDomain(ReservationDTO dto);
}
