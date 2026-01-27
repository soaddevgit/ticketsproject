package com.noticketmaster.noticket.mapper;

import com.noticketmaster.noticket.dto.EventDTO;
import com.noticketmaster.noticket.model.Event;

public class EventMapper {

    public EventDTO toDTO(Event event) {
        if (event == null) return null;

        // Calculamos los tickets disponibles
        int available = event.getMaxCapacity() - event.getTicketsSold();

        return new EventDTO(
            event.getId(),
            event.getName(),
            event.getDescription(),
            event.getDate(),
            event.getPrice(),
            available,
            event.getVenue().getName() // ¡Dato extraído de la relación!
        );
    }
}
