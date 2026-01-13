package com.hex.flightsystem.dto;

public record AirlineInfoResponseDto(
        int airlineId,
        String airlineName,
        Integer numberOfSeats,
        String flightNumber,
        double price,
        String seatNumber
) {
}
