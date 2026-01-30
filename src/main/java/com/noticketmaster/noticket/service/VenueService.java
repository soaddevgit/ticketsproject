package com.noticketmaster.noticket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.noticketmaster.noticket.model.Venue;
import com.noticketmaster.noticket.repository.VenueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;

    public Venue save(Venue venue) {
        return venueRepository.save(venue);
    }

    public List<Venue> findAll() {
        return venueRepository.findAll();
    }
}
