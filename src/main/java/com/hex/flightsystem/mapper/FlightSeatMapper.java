package com.hex.flightsystem.mapper;

import com.hex.flightsystem.dto.FlightSeatDto;
import com.hex.flightsystem.model.FlightSeat;

public class FlightSeatMapper {

    public  static FlightSeatDto entityToDto(FlightSeat flightSeat){
        return new FlightSeatDto(
                flightSeat.getSeatNumber(),
                flightSeat. getPrice (),
                flightSeat. getSeatType() .toString(),
                flightSeat.getFlight().getFlightNumber(),
                flightSeat.getFlight().getAirline().getName()
        );

    }
}
