package com.noticketmaster.noticket.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.noticketmaster.noticket.model.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    public List<Event> findByDateAfter(LocalDateTime date);
    
} 
