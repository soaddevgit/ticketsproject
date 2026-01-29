package com.noticketmaster.noticket.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.noticketmaster.noticket.dto.PurchaseRequestDTO;
import com.noticketmaster.noticket.dto.TicketResponseDTO;
import com.noticketmaster.noticket.exception.EventAlreadyPassedException;
import com.noticketmaster.noticket.exception.InvalidCapacityException;
import com.noticketmaster.noticket.exception.NoTicketsAvailableException;
import com.noticketmaster.noticket.exception.ResourceNotFoundException;
import com.noticketmaster.noticket.mapper.TicketMapper;
import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.model.Ticket;
import com.noticketmaster.noticket.model.User;
import com.noticketmaster.noticket.repository.EventRepository;
import com.noticketmaster.noticket.repository.TicketRepository;
import com.noticketmaster.noticket.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PurchaseService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    @Transactional
    public TicketResponseDTO buyTicket(PurchaseRequestDTO request) {
        Event event = eventRepository.findById(request.eventID())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Evento No Encontrado. ID: " + request.eventID()));

        User user = userRepository.findById(request.userID())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Usuario No Encontrado. ID: " + request.userID()));

        if (event.getDate().isBefore(LocalDateTime.now())) {
            throw new EventAlreadyPassedException("No puede comprar boletos para un evento pasado.");
        }

        if (event.getTicketsSold() >= event.getMaxCapacity()) {
            throw new NoTicketsAvailableException(
                    "No puede comprar boletos para '" + event.getName() + "': boletos agotados.");
        }

        event.setTicketsSold(event.getTicketsSold() + 1);
        eventRepository.save(event);

        Ticket ticket = new Ticket();
        ticket.setCode(UUID.randomUUID());
        ticket.setTradeDate(LocalDateTime.now());
        ticket.setPrice(event.getPrice());
        ticket.setEvent(event);
        ticket.setUser(user);

        Ticket savedTicket = ticketRepository.save(ticket);

        return ticketMapper.toDTO(savedTicket);
    }

    public void createEvent(Event event) {
        if (event.getMaxCapacity() > event.getVenue().getCapacity()) {
            throw new InvalidCapacityException("La capacidad del evento (" + event.getMaxCapacity() +
                    ") supera la capacidad maxima del recinto (" + event.getVenue().getCapacity() + ").");
        }
        eventRepository.save(event);
    }

    public List<TicketResponseDTO> getTicketsByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Usuario Not Encontrado. ID: " + userId);
        }

        return ticketRepository.findByUserId(userId)
                .stream()
                .map(ticketMapper::toDTO)
                .toList();
    }
}
