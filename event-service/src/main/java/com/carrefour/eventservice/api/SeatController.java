package com.carrefour.eventservice.api;

import com.carrefour.eventservice.application.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seats")
public class SeatController {
    private final EventService eventService;

    public SeatController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/{seatId}/reserve")
    public ResponseEntity<Void> reserveSeat(@PathVariable Long seatId, @RequestParam Long eventId) {
        eventService.reserveSeat(eventId, seatId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{seatId}/release")
    public ResponseEntity<Void> releaseSeat(@PathVariable Long seatId, @RequestParam Long eventId) {
        eventService.releaseSeat(eventId, seatId);
        return ResponseEntity.noContent().build();
    }
}
