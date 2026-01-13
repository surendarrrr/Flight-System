package com.hex.flightsystem.service;


import com.hex.flightsystem.dto.PassengerResponseDto;
import com.hex.flightsystem.model.Airline;
import com.hex.flightsystem.model.Booking;
import com.hex.flightsystem.repository.AirlineRepository;
import com.hex.flightsystem.repository.BookingRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@AllArgsConstructor
@Service

public class AirlineService {

    public final AirlineRepository airlineRepository;
    private final BookingRepository bookingRepository;

    public Airline getAirlineById(int airlineId) {
        return airlineRepository.findById(airlineId)
                .orElseThrow(() -> new RuntimeException("No such airline id present"));
    }



    public List<PassengerResponseDto> getPassengerInfoWithAirlineId(int airlineId) {


        return bookingRepository.getPassengerInfoWithAirlineId(airlineId);

    }

    public List<Booking> getPassengerInfoWithAirlineIdV2(int airlineId) {

        return bookingRepository.findByFlightAirlineId(airlineId);
    }
}
