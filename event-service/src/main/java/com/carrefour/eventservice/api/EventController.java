package com.carrefour.eventservice.api;

import com.carrefour.eventservice.api.dto.EventDTO;
import com.carrefour.eventservice.api.dto.SeatDTO;
import com.carrefour.eventservice.application.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventDTO> createEvent(@RequestBody EventDTO eventDTO) {
        EventDTO created = eventService.createEvent(eventDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/seats")
    public ResponseEntity<SeatDTO> addSeat(@PathVariable Long id, @RequestBody SeatDTO seatDTO) {
        SeatDTO created = eventService.addSeatToEvent(id, seatDTO);
        return ResponseEntity.ok(created);
    }
}
