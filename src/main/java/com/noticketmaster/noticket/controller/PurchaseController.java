package com.noticketmaster.noticket.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/v1/purchases")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService purchaseService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TicketResponseDTO>> getUserTickets(@PathVariable Long userId) {
        List<TicketResponseDTO> tickets = purchaseService.getTicketsByUserId(userId);
        
        return ResponseEntity.ok(tickets);
    }
    
    @PostMapping
    public ResponseEntity<TicketResponseDTO> buyTicket(@Valid @RequestBody PurchaseRequestDTO request) {
        TicketResponseDTO response = purchaseService.buyTicket(request);
        
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}