package com.hex.flightsystem.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate takeOfDate;
    private LocalTime takeOfTime;
    private String source;
    private String destination;
    private Instant arrivalTime;

    @ManyToOne
    private Flight flight;
}


