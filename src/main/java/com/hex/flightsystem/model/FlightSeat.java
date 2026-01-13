package com.hex.flightsystem.model;

import com.hex.flightsystem.enums.SeatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "flight_seats")

public class FlightSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seat_number")
    private String seatNumber;

    private double price;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;

    @ManyToOne
    private Flight flight;
}