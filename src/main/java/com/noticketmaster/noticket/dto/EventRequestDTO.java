package com.noticketmaster.noticket.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventRequestDTO(
    String name,
    String description,
    BigDecimal price,
    LocalDateTime date,
    Integer maxCapacity,
    Long venueId
) {}