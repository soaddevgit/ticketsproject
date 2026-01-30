package com.noticketmaster.noticket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.noticketmaster.noticket.exception.InvalidCapacityException;
import com.noticketmaster.noticket.exception.ResourceNotFoundException;
import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.model.Venue;
import com.noticketmaster.noticket.repository.EventRepository;
import com.noticketmaster.noticket.repository.VenueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    public Event save(Event event) {
        Venue venue = venueRepository.findById(event.getVenue().getId())
                .orElseThrow(() -> new ResourceNotFoundException("El recinto no existe"));

        if (event.getMaxCapacity() > venue.getCapacity()) {
            throw new InvalidCapacityException("La capacidad del evento (" + event.getMaxCapacity() +
                    ") no puede superar la del recinto (" + venue.getCapacity() + ")");
        }

        return eventRepository.save(event);
    }
}
