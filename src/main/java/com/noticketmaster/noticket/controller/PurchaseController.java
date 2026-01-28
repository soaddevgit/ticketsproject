package com.noticketmaster.noticket.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noticketmaster.noticket.dto.PurchaseRequestDTO;
import com.noticketmaster.noticket.dto.TicketResponseDTO;
import com.noticketmaster.noticket.service.PurchaseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/purchases")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService purchaseService;

    @PostMapping
    public ResponseEntity<TicketResponseDTO> buyTicket(@Valid @RequestBody PurchaseRequestDTO request) {
        // El servicio lanza excepciones si algo falla, y el GlobalExceptionHandler las atrapa
        TicketResponseDTO response = purchaseService.buyTicket(request);
        
        // Retornamos 201 Created
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}