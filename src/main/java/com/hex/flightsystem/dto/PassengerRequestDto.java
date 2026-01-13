package com.hex.flightsystem.dto;

import jakarta.validation.constraints.NotBlank;

public record PassengerRequestDto(


        @NotBlank
        String name,
        String contact,
        Integer age,
        String username,
        String password
) {
}
