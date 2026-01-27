package com.noticketmaster.noticket.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventDTO(Long id, String name, String description, LocalDateTime date, BigDecimal price, Integer availableTickets, String venue) {

}
