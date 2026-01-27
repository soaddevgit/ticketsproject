package com.noticketmaster.noticket.model;

import java.util.List;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity @Table(name = "venues") @Getter @Setter @ToString(exclude = "events") // Evitamos bucles si decides añadir la lista de eventos
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    @Min(1)
    private Integer capacity;

    @OneToMany(mappedBy = "venue", fetch = FetchType.LAZY)
    private List<Event> events;
}
