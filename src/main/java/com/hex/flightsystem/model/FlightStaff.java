package com.hex.flightsystem.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "flight_staff")
public class FlightStaff { //fs

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    private Employee captain;

    @OneToOne
    private Employee asstCaptain;

    @OneToOne
    private Flight flight;

}