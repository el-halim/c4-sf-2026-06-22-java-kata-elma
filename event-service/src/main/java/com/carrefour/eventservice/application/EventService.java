package com.carrefour.eventservice.application;

import com.carrefour.eventservice.api.dto.EventDTO;
import com.carrefour.eventservice.api.dto.SeatDTO;
import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.domain.model.Seat;
import com.carrefour.eventservice.domain.model.SeatStatus;
import com.carrefour.eventservice.domain.repository.EventRepository;
import com.carrefour.eventservice.domain.repository.SeatRepository;
import com.carrefour.eventservice.domain.service.EventDomainService;
import com.carrefour.eventservice.infrastructure.persistence.entity.EventEntity;
import com.carrefour.eventservice.infrastructure.persistence.mapper.EventMapper;
import com.carrefour.eventservice.infrastructure.persistence.mapper.SeatMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.IntStream;

@Service
@Transactional
public class EventService {
    private static final String EVENTNOTFOUND = "Event not found";
    private static final String SEATNOTFOUND = "Seat not found";

    private final EventRepository eventRepository;
    private final SeatRepository seatRepository;
    private final EventMapper eventMapper;
    private final SeatMapper seatMapper;
    private final EventDomainService eventDomainService;

    public EventService(
            EventRepository eventRepository,
            SeatRepository seatRepository,
            EventMapper eventMapper,
            SeatMapper seatMapper,
            EventDomainService eventDomainService
    ) {
        this.eventRepository = eventRepository;
        this.seatRepository = seatRepository;
        this.eventMapper = eventMapper;
        this.seatMapper = seatMapper;
        this.eventDomainService = eventDomainService;
    }

    public EventDTO createEvent(EventDTO eventDTO) {
        Event event = eventMapper.toDomain(eventDTO);
        for (int i = 1; i <= eventDTO.availableSeats(); i++) {
            Seat seat = Seat.builder()
                    .seatNumber("S" + i)
                    .status(SeatStatus.AVAILABLE)
                    .build();

            event.addSeat(seat);
        }


        Event saved = eventRepository.save(event);
        return eventMapper.toDto(saved);
    }

    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(eventMapper::toDto)
                .toList();
    }

    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(EVENTNOTFOUND));
        return eventMapper.toDto(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public SeatDTO addSeatToEvent(Long eventId, SeatDTO seatDTO) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException(EVENTNOTFOUND));
        Seat seat = seatMapper.toDomain(seatDTO);
        event.addSeat(seat);
        eventRepository.save(event);
        return seatMapper.toDto(seat);
    }

    public void reserveSeat(Long eventId, Long seatId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException(EVENTNOTFOUND));
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new IllegalArgumentException(SEATNOTFOUND));

        if (eventDomainService.canReserveSeat(event, seat)) {
            seat.reserve();
            seatRepository.save(seat);
        } else {
            throw new IllegalStateException("Seat cannot be status");
        }
    }

    public void releaseSeat(Long eventId, Long seatId) {
        eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException(EVENTNOTFOUND));
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new IllegalArgumentException(SEATNOTFOUND));

        if (!seat.getStatus().equals(SeatStatus.AVAILABLE)) {
            seat.release();
            seatRepository.save(seat);
        } else {
            throw new IllegalStateException("Seat is not status, cannot release");
        }
    }

}
