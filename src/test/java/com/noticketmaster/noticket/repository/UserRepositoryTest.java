package com.noticketmaster.noticket.repository;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import com.noticketmaster.noticket.model.User;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Debería guardar un usuario y recuperarlo por email")
    void saveAndFindUserTest() {
        // ARRANGE
        User user = new User();
        user.setName("Alice Smith");
        user.setEmail("alice@example.com");

        // ACT
        User savedUser = userRepository.save(user);
        
        // Aquí usamos el método findById que ya viene en JpaRepository
        User foundUser = userRepository.findById(savedUser.getId()).orElse(null);

        // ASSERT
        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getEmail()).isEqualTo("alice@example.com");
        assertThat(foundUser.getName()).isEqualTo("Alice Smith");
    }

    @Test
    @DisplayName("Debería fallar al intentar guardar un email duplicado")
    void uniqueEmailTest() {
        // ARRANGE
        User user1 = new User();
        user1.setName("User 1");
        user1.setEmail("duplicate@example.com");
        userRepository.save(user1);

        User user2 = new User();
        user2.setName("User 2");
        user2.setEmail("duplicate@example.com");

        // ACT & ASSERT
        // Verificamos que al intentar guardar el segundo, lance una excepción de persistencia
        assertThrows(DataIntegrityViolationException.class, () -> {
            userRepository.saveAndFlush(user2); 
        });
    }
}
