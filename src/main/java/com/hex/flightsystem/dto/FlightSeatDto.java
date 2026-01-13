package com.hex.flightsystem.dto;

import com.hex.flightsystem.enums.SeatType;

public record FlightSeatDto(

        String seatNumber,
        Double price,
        String seatType,
        String flightNumber,
        String airlineName


) {
}

