package com.noticketmaster.noticket.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventAdminDTO(
    Long id,
    String name,
    BigDecimal price,
    LocalDateTime date,
    Integer maxCapacity,
    Integer ticketsSold,
    String venueName
) {}