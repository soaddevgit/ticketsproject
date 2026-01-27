package com.noticketmaster.noticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.noticketmaster.noticket.model.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long>{

}
