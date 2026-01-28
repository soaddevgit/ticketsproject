package com.noticketmaster.noticket.mapper;

import org.springframework.stereotype.Component;

import com.noticketmaster.noticket.dto.TicketResponseDTO;
import com.noticketmaster.noticket.model.Ticket;

@Component
public class TicketMapper {

    public TicketResponseDTO toDTO(Ticket ticket) {
        if (ticket == null)
            return null;
        
        return new TicketResponseDTO(
            ticket.getCode(), 
            ticket.getEvent().getName(), 
            ticket.getEvent().getDate(),
            ticket.getUser().getName(),
            ticket.getEvent().getVenue().getName()
        );
    }
}
