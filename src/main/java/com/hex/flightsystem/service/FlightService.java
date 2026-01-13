package com.hex.flightsystem.service;

import com.hex.flightsystem.dto.AirlineInfoResponseDto;
import com.hex.flightsystem.dto.FlightDto;
import com.hex.flightsystem.dto.FlightSeatDto;
import com.hex.flightsystem.dto.PassengerResponseDto;
import com.hex.flightsystem.enums.SeatType;
import com.hex.flightsystem.exceptions.ResourceNotFoundException;
import com.hex.flightsystem.mapper.FlightMapper;
import com.hex.flightsystem.mapper.FlightSeatMapper;
import com.hex.flightsystem.model.*;
import com.hex.flightsystem.repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Service


public class FlightService {

    private final FlightMapper flightMapper;
    private final AirlineService airlineService;
    private final FlightRepository flightRepository;
    private final FlightSeatRepository flightSeatRepository;
    private final AirlineRepository airlineRepository;
    private final FlightStaffRepository flightStaffRepository;
    private final ScheduleRepository scheduleRepository;


    public Flight getFlightById(int flightId){
        return flightRepository
                .findById(flightId)
                .orElseThrow(() -> new ResourceNotFoundException("flight not found"));

    }

    public Flight postFlight(int airlineId, FlightDto flightDto) {

        Flight flight= flightMapper.dtoToEntity(flightDto);
        Airline airline = airlineService.getAirlineById(airlineId);

        flight.setAirline(airline);
        return flightRepository.save(flight);
    }

    public Flight updateFlight(int flightId, FlightDto flightDto) {


        Flight flightDb = getFlightById(flightId);
        Flight  flightUi = flightMapper.dtoToEntity(flightDto);


        flightDb.setFlightNumber(flightUi.getFlightNumber());
        flightDb.setNumberOfSeats(flightUi.getNumberOfSeats());
        return flightRepository.save(flightDb);

    }

    public void deleteFlight(int flightId) {

        Flight flightDb =  flightRepository.findByIdAndActiveTrue(flightId)
                .orElseThrow(()-> new  ResourceNotFoundException("flight not found"));

        flightDb.setActive(false);

        flightRepository.save(flightDb);
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public List<Flight> getAllActiveFlights() {

        return  flightRepository.findAllByActiveTrue();
    }





    public List<FlightSeatDto> getAllFlightSeatInfoWithFlightAndAirline(int flightId) {

//            Flight flight = flightRepository.findByIdAndActiveTrue(flightId)
//                    .orElseThrow(() -> new ResourceNotFoundException("Flight does not exist" ));

        List<FlightSeat> flightSeatDb = flightSeatRepository.findByFlightIdAndFlightActiveTrue(flightId);

        return flightSeatDb
                .stream()
                .map(FlightSeatMapper::entityToDto)
                .toList();

    }

    public List<AirlineInfoResponseDto> getAirlineInfoWithFlightAndSeat(int airlineId) {

        Airline airline = airlineService.getAirlineById(airlineId);

        return airlineRepository.getAirlineInfoWithFlightAndSeat(airlineId);

    }

    public FlightStaff getStaffInfoWithFlightId(int flightId) {

        Flight flight = flightRepository.findByIdAndActiveTrue(flightId)
                .orElseThrow(() -> new ResourceNotFoundException("flight not found"));


        return flightStaffRepository.getFlightStaffInfoWithFlightId(flightId);




    }

    public List<FlightStaff> getFlightStaffByAirline(int airlineId) {
        return flightStaffRepository.getFlightStaffByAirline(airlineId);


    }

    public List<Schedule> getFlightsBySource(String source) {

        return scheduleRepository.getFlightsBySource(source);

    }


    public List<PassengerResponseDto> getPassengerInfoWithSourceDate(String source, LocalDate takeOfDate) {

        return scheduleRepository.getPassengerInfoWithSourceDate(source,takeOfDate);
    }

    public List<FlightSeat> getFlightSeatsByAirlineAndSeatType(int airlineId, SeatType seatType) {

        return flightSeatRepository.getFlightSeatsByAirlineAndSeatType(airlineId,seatType);

    }
}

