package com.noticketmaster.noticket.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record TicketResponseDTO(UUID ticketCode, String eventName, LocalDateTime eventDate, String userName, String venue) {

}
