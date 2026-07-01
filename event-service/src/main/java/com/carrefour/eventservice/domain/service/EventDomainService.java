package com.carrefour.eventservice.domain.service;

import com.carrefour.eventservice.domain.model.Event;
import com.carrefour.eventservice.domain.model.Seat;
import org.springframework.stereotype.Service;

@Service
public class EventDomainService {
    public boolean canReserveSeat(Event event, Seat seat) {
        return !seat.isReserved() && event.hasAvailableSeats();
    }
}
