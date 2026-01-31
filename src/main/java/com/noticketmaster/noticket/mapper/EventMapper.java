package com.noticketmaster.noticket.mapper;

import org.springframework.stereotype.Component;

import com.noticketmaster.noticket.dto.EventAdminDTO;
import com.noticketmaster.noticket.dto.EventDTO;
import com.noticketmaster.noticket.model.Event;

@Component
public class EventMapper {

    public EventDTO toDTO(Event event) {
        if (event == null)
            return null;

        // Calculamos los tickets disponibles
        int available = event.getMaxCapacity() - event.getTicketsSold();

        String venueName = (event.getVenue() != null) ? event.getVenue().getName() : "Lugar no definido";

        return new EventDTO(
                event.getId(),
                event.getName(),
                event.getDescription(),
                event.getDate(),
                event.getPrice(),
                available,
                venueName
        );
    }

    public EventAdminDTO toAdminDTO(Event event) {
        return new EventAdminDTO(
                event.getId(),
                event.getName(),
                event.getPrice(),
                event.getDate(),
                event.getMaxCapacity(),
                event.getTicketsSold(),
                event.getVenue().getName());
    }
}
