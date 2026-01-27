package com.noticketmaster.noticket.mapper;

import com.noticketmaster.noticket.dto.TicketResponseDTO;
import com.noticketmaster.noticket.model.Ticket;

public class TicketMapper {

    public TicketResponseDTO toDTO(Ticket ticket) {
        if (ticket == null)
            return null;
        return new TicketResponseDTO(ticket.getCode(), ticket.getEvent().getName(), ticket.getEvent().getDate(),
                ticket.getUser().getName());
    }
}
