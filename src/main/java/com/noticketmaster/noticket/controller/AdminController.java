package com.noticketmaster.noticket.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noticketmaster.noticket.dto.EventAdminDTO;
import com.noticketmaster.noticket.dto.EventRequestDTO;
import com.noticketmaster.noticket.dto.VenueDTO;
import com.noticketmaster.noticket.service.EventService;
import com.noticketmaster.noticket.service.VenueService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final EventService eventService;
    private final VenueService venueService;

    @GetMapping("/venues")
    public ResponseEntity<List<VenueDTO>> getAllVenues() {
        return ResponseEntity.ok(venueService.findAll());
    }

    @PostMapping("/venues")
    public ResponseEntity<VenueDTO> createVenue(@Valid @RequestBody VenueDTO venueDTO) {
        return new ResponseEntity<>(venueService.save(venueDTO), HttpStatus.CREATED);
    }

    @GetMapping("/events")
    public ResponseEntity<List<EventAdminDTO>> getEvents() {
        return ResponseEntity.ok(eventService.findAllForAdmin());
    }

    @PostMapping("/events")
    public ResponseEntity<String> createEvent(@Valid @RequestBody EventRequestDTO eventdDto) {
        eventService.save(eventdDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Evento creado exitosamente");
    }

    @DeleteMapping("/events/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}
