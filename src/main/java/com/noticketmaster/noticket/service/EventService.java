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
        // 1. Buscar el recinto (usando el ID que viene en el DTO)
        Venue venue = venueRepository.findById(dto.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("El recinto con ID " + dto.venueId() + " no existe"));

        // 2. Validar capacidad (Regla de negocio)
        if (dto.maxCapacity() > venue.getCapacity()) {
            throw new InvalidCapacityException("La capacidad del evento (" + dto.maxCapacity() +
                    ") no puede superar la del recinto (" + venue.getCapacity() + ")");
        }

        // 3. Convertir DTO a Entidad para persistir
        Event event = new Event();
        event.setName(dto.name());
        event.setDescription(dto.description());
        event.setPrice(dto.price());
        event.setDate(dto.date());
        event.setMaxCapacity(dto.maxCapacity());
        event.setTicketsSold(0); // Todo evento nuevo empieza en 0
        event.setVenue(venue); // Vinculamos la entidad completa

        // 4. Guardar y devolver el DTO de respuesta
        Event savedEvent = eventRepository.save(event);
        return eventMapper.toAdminDTO(savedEvent);
    }
}
