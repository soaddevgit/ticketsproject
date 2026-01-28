package com.noticketmaster.noticket.dto;

import jakarta.validation.constraints.NotNull;

public record PurchaseRequestDTO(@NotNull(message = "El ID del evento es obligatorio")
    Long eventID,
    
    @NotNull(message = "El ID del usuario es obligatorio")
    Long userID, String venue) {

    
}
