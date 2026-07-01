package com.carrefour.eventservice.application;

import com.carrefour.eventservice.api.dto.EventDTO;
import com.carrefour.eventservice.api.dto.SeatDTO;
import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.domain.model.Seat;
import com.carrefour.eventservice.domain.repository.EventRepository;
import com.carrefour.eventservice.infrastructure.persistence.mapper.EventMapper;
import com.carrefour.eventservice.infrastructure.persistence.mapper.SeatMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EventService {
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final SeatMapper seatMapper;

    public EventService(EventRepository eventRepository, EventMapper eventMapper, SeatMapper seatMapper) {
        this.eventRepository = eventRepository;
        this.eventMapper = eventMapper;
        this.seatMapper = seatMapper;
    }

    public EventDTO createEvent(EventDTO eventDTO) {
        Event event = eventMapper.toDomain(eventDTO);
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
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
        return eventMapper.toDto(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public SeatDTO addSeatToEvent(Long eventId, SeatDTO seatDTO) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
        Seat seat = seatMapper.toDomain(seatDTO);
        event.addSeat(seat);
        eventRepository.save(event);
        return seatMapper.toDto(seat);
    }

    public void reserveSeat(Long eventId, Long seatId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
        Seat seat = event.getSeats().stream()
                .filter(s -> s.getId().equals(seatId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Seat not found"));

        if (!seat.isReserved()) {
            seat.reserve();
            eventRepository.save(event);
        } else {
            throw new IllegalStateException("Seat already reserved");
        }
    }

    public void releaseSeat(Long seatId) {
        // logique similaire
    }

}
