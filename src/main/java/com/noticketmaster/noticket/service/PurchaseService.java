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
        // 1. BUSCAR Y VALIDAR EXISTENCIA
        Event event = eventRepository.findById(request.eventID())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Event Not Found. ID: " + request.eventID()));

        User user = userRepository.findById(request.userID())
                .orElseThrow(
                        () -> new ResourceNotFoundException("User Not Found. ID: " + request.userID()));

        // 2. VALIDACIONES DE NEGOCIO
        // A. ¿El evento ya pasó?
        if (event.getDate().isBefore(LocalDateTime.now())) {
            throw new EventAlreadyPassedException("Cannot purchase tickets for a past event.");
        }

        // B. ¿Hay capacidad disponible?
        if (event.getTicketsSold() >= event.getMaxCapacity()) {
            throw new NoTicketsAvailableException(
                    "Cannot purchase tickets for '" + event.getName() + "': tickets are sold out.");
        }

        // 3. ACTUALIZAR EL EVENTO
        // Incrementamos el contador de ventas
        event.setTicketsSold(event.getTicketsSold() + 1);
        eventRepository.save(event);

        // 4. CREAR EL TICKET
        Ticket ticket = new Ticket();
        ticket.setCode(UUID.randomUUID());
        ticket.setTradeDate(LocalDateTime.now());
        ticket.setPrice(event.getPrice());
        ticket.setEvent(event);
        ticket.setUser(user);

        Ticket savedTicket = ticketRepository.save(ticket);

        // 5. MAPEAR A DTO Y RETORNAR
        return ticketMapper.toDTO(savedTicket);
    }

    public void createEvent(Event event) {
        // Validamos que el evento quepa en el lugar físico
        if (event.getMaxCapacity() > event.getVenue().getCapacity()) {
            throw new InvalidCapacityException("The event capacity (" + event.getMaxCapacity() +
                    ") is greater than the venue capacity (" + event.getVenue().getCapacity() + ").");
        }
        eventRepository.save(event);
    }

    public List<TicketResponseDTO> getTicketsByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User Not Found. ID: " + userId);
        }

        return ticketRepository.findByUserId(userId)
                .stream()
                .map(ticketMapper::toDTO)
                .toList();
    }
}
