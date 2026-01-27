package com.noticketmaster.noticket.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.model.Ticket;
import com.noticketmaster.noticket.model.User;

@DataJpaTest
public class TicketRepositoryTest {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Debería encontrar tickets asociados a un ID de usuario")
    void findByUserIdTest() {
        // 1. ARRANGE (Preparar el ecosistema)
        
        Event event = new Event();
        event.setName("Festival Tech");
        event.setDescription("Concierto de prueba");
        event.setDate(LocalDateTime.now().plusDays(5));
        event.setMaxCapacity(50);
        event.setTicketsSold(0);
        event.setPrice(new BigDecimal("100.00"));
        Event savedEvent = eventRepository.save(event);

        User user = new User();
        user.setName("Juan Perez");
        user.setEmail("juan@example.com");
        User savedUser = userRepository.save(user);

        // Ahora creamos el Ticket vinculando ambos
        Ticket ticket = new Ticket();
        ticket.setCode(UUID.randomUUID());
        ticket.setTradeDate(LocalDateTime.now());
        ticket.setPrice(savedEvent.getPrice());
        ticket.setEvent(savedEvent); // Relación @ManyToOne
        ticket.setUser(savedUser);   // Relación @ManyToOne
        ticketRepository.save(ticket);

        // 2. ACT (Ejecutar la consulta personalizada)
        List<Ticket> userTickets = ticketRepository.findByUserId(savedUser.getId());

        // 3. ASSERT (Verificar resultados con AssertJ)
        assertThat(userTickets).isNotEmpty();
        assertThat(userTickets).hasSize(1);
        assertThat(userTickets.get(0).getEvent().getName()).isEqualTo("Festival Tech");
        assertThat(userTickets.get(0).getUser().getEmail()).isEqualTo("juan@example.com");
    }
}
