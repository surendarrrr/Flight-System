package com.hex.flightsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



public record FlightDto(

        @NotBlank
        @Size(min = 1, max = 50)
        String flightNumber,
        Integer numberOfSeats) {
}
