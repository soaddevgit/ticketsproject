package com.noticketmaster.noticket.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.noticketmaster.noticket.model.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long>{

    public List<Ticket> findByUserId(Long id);
}
