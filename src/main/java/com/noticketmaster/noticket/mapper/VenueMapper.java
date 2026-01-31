package com.noticketmaster.noticket.mapper;

import org.springframework.stereotype.Component;

import com.noticketmaster.noticket.dto.VenueDTO;
import com.noticketmaster.noticket.model.Venue;

@Component
public class VenueMapper {

    public VenueDTO toDTO( Venue venue){
        if (venue == null) {
            return null;
        }

        return new VenueDTO(
            venue.getId(), 
            venue.getName(),
            venue.getCapacity(),
            venue.getAddress());
    }
    
    public Venue ToEntity( VenueDTO venueDTO){
        if (venueDTO == null) {
            return null;
        }

        return new Venue(
            venueDTO.id(),
            venueDTO.name(),
            venueDTO.address(),
            venueDTO.capacity(),
            null
        );
    }
}
