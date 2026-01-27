package com.noticketmaster.noticket.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;

import com.noticketmaster.noticket.model.Venue;

@DataJpaTest
public class VenueRepositoryTest {

    @Autowired
    private VenueRepository venueRepository;

    @Test
    @DisplayName("Debería guardar un lugar correctamente")
    void saveVenueTest() {
        // Arrange
        Venue venue = new Venue();
        venue.setName("Auditorio Nacional");
        venue.setAddress("Reforma 50");
        venue.setCapacity(10000);

        // Act
        Venue saved = venueRepository.save(venue);

        // Assert
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCapacity()).isEqualTo(10000);
    }
}
