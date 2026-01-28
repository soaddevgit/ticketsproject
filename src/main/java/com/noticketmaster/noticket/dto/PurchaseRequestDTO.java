package com.noticketmaster.noticket.dto;

import jakarta.validation.constraints.NotNull;

public record PurchaseRequestDTO(@NotNull(message = "ID No Added") Long eventID, @NotNull(message = "User No Added") Long userID) {

}
