package com.noticketmaster.noticket.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.noticketmaster.noticket.model.Event;

@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    @Test
    @DisplayName("Debería guardar un evento y encontrarlo por ID")
    void saveAndFindTest() {
        // 1. ARRANGE (Preparar el escenario)
        Event event = new Event();
        event.setName("Rock Festival");
        event.setDescription("El mejor festival del año");
        event.setDate(LocalDateTime.now().plusDays(10)); // 10 días en el futuro
        event.setMaxCapacity(100);
        event.setTicketsSold(0);
        event.setPrice(new BigDecimal("50.00"));

        // 2. ACT (Ejecutar la acción)
        Event savedEvent = eventRepository.save(event);

        // 3. ASSERT (Verificar que el resultado es el esperado)
        // Usamos assertThat de AssertJ para que sea legible
        assertNotNull(savedEvent.getId());
        assertEquals("Rock Festival", savedEvent.getName());
    }

    @Test
    void findByDateAfterTest() {
        // ARRANGE
        Event pastEvent = new Event();
        pastEvent.setName("Evento Pasado");
        pastEvent.setDate(LocalDateTime.now().minusDays(1)); // Ayer
        pastEvent.setDescription("El mejor festival del año");
        pastEvent.setMaxCapacity(100);
        pastEvent.setTicketsSold(0);
        pastEvent.setPrice(new BigDecimal("50.00"));

        Event futureEvent = new Event();
        futureEvent.setName("Evento Futuro");
        futureEvent.setDate(LocalDateTime.now().plusDays(1)); // Mañana
        futureEvent.setDescription("El mejor festival del año");
        futureEvent.setMaxCapacity(200);
        futureEvent.setTicketsSold(0);
        futureEvent.setPrice(new BigDecimal("50.00"));

        eventRepository.save(pastEvent);
        eventRepository.save(futureEvent);

        // ACT
        List<Event> results = eventRepository.findByDateAfter(LocalDateTime.now());

        // ASSERT (Usando estilo AssertJ)
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Evento Futuro");
    }
}
