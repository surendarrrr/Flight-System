package com.hex.flightsystem.dto;

import java.time.LocalDate;

public record PassengerResponseDto(
        int passengerId,
        String passengerName,
        LocalDate dateOfRegistration,
        String contact,
        LocalDate bookingDate,
        String flightNumber,
        String airlineName

) {
}
