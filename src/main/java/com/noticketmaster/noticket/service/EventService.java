package com.noticketmaster.noticket.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.noticketmaster.noticket.dto.EventAdminDTO;
import com.noticketmaster.noticket.dto.EventDTO;
import com.noticketmaster.noticket.dto.EventRequestDTO;
import com.noticketmaster.noticket.exception.InvalidCapacityException;
import com.noticketmaster.noticket.exception.ResourceNotFoundException;
import com.noticketmaster.noticket.mapper.EventMapper;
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
    private final EventMapper eventMapper;

    public List<EventDTO> findAllForUser() {
        return eventRepository.findByDateAfter(LocalDateTime.now())
                .stream()
                .map(eventMapper::toDTO)
                .toList();
    }

    public List<EventAdminDTO> findAllForAdmin() {
        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toAdminDTO)
                .toList();
    }

    public EventAdminDTO save(EventRequestDTO dto) {
        Venue venue = venueRepository.findById(dto.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("El recinto con ID " + dto.venueId() + " no existe"));

        if (dto.maxCapacity() > venue.getCapacity()) {
            throw new InvalidCapacityException("La capacidad del evento (" + dto.maxCapacity() +
                    ") no puede superar la del recinto (" + venue.getCapacity() + ")");
        }

        Event event = new Event();
        event.setName(dto.name());
        event.setDescription(dto.description());
        event.setPrice(dto.price());
        event.setDate(dto.date());
        event.setMaxCapacity(dto.maxCapacity());
        event.setTicketsSold(0);
        event.setVenue(venue);

        Event savedEvent = eventRepository.save(event);
        return eventMapper.toAdminDTO(savedEvent);
    }

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("El evento no existe");
        }
        eventRepository.deleteById(id);
    }
}
