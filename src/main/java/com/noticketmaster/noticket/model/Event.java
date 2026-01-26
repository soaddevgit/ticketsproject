package com.noticketmaster.noticket.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Entity
@Table(name = "events")
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String name;
     @Column(nullable = false, length = 100)
    private String description;
    private LocalDateTime date;
     @Column(nullable = false) @Min(0)
    private Integer maxCapacity;
     @Column(nullable = false)
    private Integer ticketsSold=0;
     @Column(nullable = false)
    private BigDecimal price;

}
