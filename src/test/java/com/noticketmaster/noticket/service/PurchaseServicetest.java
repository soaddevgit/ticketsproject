package com.noticketmaster.noticket.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.assertj.core.api.Assertions.assertThat;

import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;

import static org.mockito.ArgumentMatchers.any;

import com.noticketmaster.noticket.dto.EventRequestDTO;
import com.noticketmaster.noticket.dto.PurchaseRequestDTO;
import com.noticketmaster.noticket.exception.InvalidCapacityException;
import com.noticketmaster.noticket.mapper.TicketMapper;
import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.model.Ticket;
import com.noticketmaster.noticket.model.User;
import com.noticketmaster.noticket.model.Venue;
import com.noticketmaster.noticket.repository.EventRepository;
import com.noticketmaster.noticket.repository.TicketRepository;
import com.noticketmaster.noticket.repository.UserRepository;
import com.noticketmaster.noticket.repository.VenueRepository;
import com.noticketmaster.noticket.exception.NoTicketsAvailableException;

@ExtendWith(MockitoExtension.class)
class PurchaseServiceTest {

    @Mock
    private VenueRepository venueRepository;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private TicketMapper ticketMapper;

    @InjectMocks
    private EventService eventService;

    @InjectMocks
    private PurchaseService purchaseService;

    @Test
    @DisplayName("Debería lanzar excepción si la capacidad del evento supera la del Venue")
    void createEvent_ShouldThrowException_WhenCapacityExceedsVenue() {
        // 1. ARRANGE
        Venue venue = new Venue();
        venue.setId(1L);
        venue.setCapacity(100);

        EventRequestDTO eventRequest = new EventRequestDTO(
                "Concierto Duki",
                "Es divertido",
                BigDecimal.valueOf(5000.0),
                LocalDateTime.now().plusDays(10),
                150,
                1L
        );

        when(venueRepository.findById(1L)).thenReturn(Optional.of(venue));

        // 2. ACT & ASSERT
        assertThrows(InvalidCapacityException.class, () -> {
            eventService.save(eventRequest);
        });

        verify(eventRepository, never()).save(any(Event.class));
    }

    @Test
    @DisplayName("Debería guardar el evento si la capacidad es válida")
    void createEvent_ShouldSave_WhenCapacityIsOk() {
        // 1. ARRANGE
        Venue venue = new Venue();
        venue.setId(1L);
        venue.setCapacity(500);

        EventRequestDTO eventRequest = new EventRequestDTO(
                "Concierto Duki",
                "Es divertido",
                BigDecimal.valueOf(5000.0),
                LocalDateTime.now().plusDays(10),
                150, 
                1L 
        );

        // 2. ACT
        eventService.save(eventRequest);

        // 3. ASSERT
        verify(eventService, times(1)).save(eventRequest);
    }

    @Test
    @DisplayName("Debería lanzar NoTicketsAvailableException cuando el evento está lleno")
    void buyTicket_ShouldThrowException_WhenEventIsFull() {
        // 1. ARRANGE
        Long eventId = 1L;
        Long userId = 2L;

        Event fullEvent = new Event();
        fullEvent.setName("Sold Out Concert");
        fullEvent.setMaxCapacity(100);
        fullEvent.setTicketsSold(100);
        fullEvent.setDate(LocalDateTime.now().plusDays(1));

        User user = new User();
        user.setId(userId);

        when(eventRepository.findById(eventId)).thenReturn(Optional.of(fullEvent));
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        PurchaseRequestDTO request = new PurchaseRequestDTO(eventId, userId);

        // 2. ACT & ASSERT
        assertThrows(NoTicketsAvailableException.class, () -> {
            purchaseService.buyTicket(request);
        });

        // 3. VERIFY
        verify(ticketRepository, never()).save(any(Ticket.class));
        assertThat(fullEvent.getTicketsSold()).isEqualTo(100);
    }
}