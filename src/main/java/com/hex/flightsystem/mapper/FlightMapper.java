package com.hex.flightsystem.mapper;

import com.hex.flightsystem.dto.FlightDto;
import com.hex.flightsystem.model.Flight;
import org.springframework.stereotype.Component;


@Component
public class FlightMapper {

        public Flight dtoToEntity(FlightDto flightDto){
            Flight flight = new Flight();
            flight.setFlightNumber(flightDto.flightNumber());
            flight.setNumberOfSeats(flightDto.numberOfSeats());
            return flight;
        }

}
