package com.noticketmaster.noticket.config;

import com.noticketmaster.noticket.model.Event;
import com.noticketmaster.noticket.model.User;
import com.noticketmaster.noticket.model.Venue;
import com.noticketmaster.noticket.repository.EventRepository;
import com.noticketmaster.noticket.repository.UserRepository;
import com.noticketmaster.noticket.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final VenueRepository venueRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Crear un Venue (Lugar)
        Venue stadium = new Venue();
        stadium.setName("Movistar Arena");
        stadium.setAddress("Humboldt 450");
        stadium.setCapacity(15000);
        venueRepository.save(stadium);

        // Crear un Usuario
        User user = new User();
        user.setName("Juan Perez");
        user.setEmail("juan.perez@email.com");
        userRepository.save(user);

        // Crear un Evento
        Event concert = new Event();
        concert.setName("Duki - A.D.A Tour");
        concert.setDescription("El show más esperado del año");
        concert.setDate(LocalDateTime.now().plusMonths(3));
        concert.setPrice(new BigDecimal("45000.00"));
        concert.setMaxCapacity(12000);
        concert.setTicketsSold(0);
        concert.setVenue(stadium);
        eventRepository.save(concert);

        System.out.println(">> Base de datos inicializada con datos de prueba.");
    }
}