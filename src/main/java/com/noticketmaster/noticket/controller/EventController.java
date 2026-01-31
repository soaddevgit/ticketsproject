package com.noticketmaster.noticket.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.noticketmaster.noticket.dto.EventDTO;
import com.noticketmaster.noticket.service.EventService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllAvailableEvents() {
        return ResponseEntity.ok(eventService.findAllForUser());
    }
}