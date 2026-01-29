package com.noticketmaster.noticket.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noticketmaster.noticket.dto.EventDTO;
import com.noticketmaster.noticket.mapper.EventMapper;
import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.repository.EventRepository;
import com.noticketmaster.noticket.service.PurchaseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final PurchaseService purchaseService;
    
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllAvailableEvents() {
        List<EventDTO> events = eventRepository.findByDateAfter(LocalDateTime.now())
                .stream()
                .map(eventMapper::toDTO)
                .toList();

        return ResponseEntity.ok(events);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return eventRepository.findById(id)
                .map(eventMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createEvent(@Valid @RequestBody Event event) {
        purchaseService.createEvent(event);
        return ResponseEntity.status(HttpStatus.CREATED).body("Evento creado exitosamente");
    }
}