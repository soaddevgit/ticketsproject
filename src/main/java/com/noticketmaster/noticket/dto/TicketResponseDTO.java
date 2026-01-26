package com.noticketmaster.noticket.dto;

import java.time.LocalDateTime;

public record TicketResponseDTO(String ticketCode, String eventName, LocalDateTime eventDate, String userName) {

}
