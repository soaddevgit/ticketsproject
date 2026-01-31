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
import com.noticketmaster.noticket.exception.NoTicketsAvailableException;

@ExtendWith(MockitoExtension.class)
class PurchaseServiceTest {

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

    // @Test
    // @DisplayName("Debería lanzar excepción si la capacidad del evento supera la del Venue")
    // void createEvent_ShouldThrowException_WhenCapacityExceedsVenue() {
    //     // 1. ARRANGE
    //     Venue venue = new Venue();
    //     venue.setCapacity(100); // El lugar solo tiene 100 asientos

    //     EventRequestDTO event = new EventRequestDTO();
    //     event.maxCapacity(); // El evento intenta meter 150
    //     event.venueId();

    //     // 2. ACT & ASSERT
    //     assertThrows(InvalidCapacityException.class, () -> {
    //         eventService.save(event);
    //     });

    //     // Verificamos que NUNCA se llamó al save del repositorio
    //     verify(eventRepository, never()).save(any(Event.class));
    // }

    // @Test
    // @DisplayName("Debería guardar el evento si la capacidad es válida")
    // void createEvent_ShouldSave_WhenCapacityIsOk() {
    //     // 1. ARRANGE
    //     Venue venue = new Venue();
    //     venue.setCapacity(500);

    //     EventRequestDTO event = new EventRequestDTO();
    //     event.maxCapacity();
    //     event.venueId();

    //     // 2. ACT
    //     eventService.save(event);

    //     // 3. ASSERT
    //     // Verificamos que el repositorio sí recibió la orden de guardar una vez
    //     verify(eventService, times(1)).save(event);
    // }

    @Test
    @DisplayName("Debería lanzar NoTicketsAvailableException cuando el evento está lleno")
    void buyTicket_ShouldThrowException_WhenEventIsFull() {
        // 1. ARRANGE
        Long eventId = 1L;
        Long userId = 2L;

        // Creamos un evento que ya alcanzó su capacidad máxima
        Event fullEvent = new Event();
        fullEvent.setName("Sold Out Concert");
        fullEvent.setMaxCapacity(100);
        fullEvent.setTicketsSold(100); // <--- Lleno
        fullEvent.setDate(LocalDateTime.now().plusDays(1)); // Fecha válida

        User user = new User();
        user.setId(userId);

        // Programamos los Mocks (Stubbing)
        when(eventRepository.findById(eventId)).thenReturn(Optional.of(fullEvent));
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        PurchaseRequestDTO request = new PurchaseRequestDTO(eventId, userId);

        // 2. ACT & ASSERT
        assertThrows(NoTicketsAvailableException.class, () -> {
            purchaseService.buyTicket(request);
        });

        // 3. VERIFY
        // Muy importante: verificar que NUNCA se intentó guardar un ticket
        verify(ticketRepository, never()).save(any(Ticket.class));
        // Y que el contador de ventas no se incrementó más allá del límite
        assertThat(fullEvent.getTicketsSold()).isEqualTo(100);
    }
}