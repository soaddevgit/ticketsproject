package com.noticketmaster.noticket.dto;

public record VenueDTO(
    Long id,
    String name,
    Integer capacity,
    String address
) {}