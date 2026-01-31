package com.noticketmaster.noticket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.noticketmaster.noticket.dto.VenueDTO;
import com.noticketmaster.noticket.mapper.VenueMapper;
import com.noticketmaster.noticket.model.Venue;
import com.noticketmaster.noticket.repository.VenueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VenueService {

    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    public List<VenueDTO> findAllDTOs() {
        return venueRepository.findAll()
                .stream()
                .map(venueMapper::toDTO)
                .toList();
    }

    public VenueDTO save(VenueDTO venueDTO) {
        Venue savedVenue = venueRepository.save(venueMapper.ToEntity(venueDTO));
        return venueMapper.toDTO(savedVenue);
    }
}
