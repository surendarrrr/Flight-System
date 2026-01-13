package com.hex.flightsystem.controller;


import com.hex.flightsystem.dto.*;
import com.hex.flightsystem.enums.JobTitle;
import com.hex.flightsystem.enums.SeatType;
import com.hex.flightsystem.model.*;
import com.hex.flightsystem.repository.BookingRepository;
import com.hex.flightsystem.service.AirlineService;
import com.hex.flightsystem.service.BookingService;
import com.hex.flightsystem.service.EmployeeService;
import com.hex.flightsystem.service.FlightService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/flight")

public class FlightController {

    private final EmployeeService employeeService;
    private final AirlineService airlineService;
    private final BookingRepository bookingRepository;
    private final BookingService bookingService;
    private FlightService flightService;

    @PostMapping("/{airlineId}")
    public Flight postFlight(@PathVariable int airlineId,
                             @Valid @RequestBody FlightDto flightDto){

        return flightService.postFlight(airlineId, flightDto);

    }


    @PutMapping("/{flightId}")
    public Flight updateFlight(@PathVariable int flightId,
                             @Valid @RequestBody FlightDto flightDto){
        return flightService.updateFlight(flightId,flightDto);
    }


    @DeleteMapping("/{flightId}")
    public ResponseEntity<?> deleteFlight(@PathVariable int flightId){

        flightService.deleteFlight(flightId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public List<Flight> getAllFlights(){

        return flightService.getAllFlights();
    }

    @GetMapping("/all/v2")
    public List<Flight> getAllActiveFlights(){
        return flightService.getAllActiveFlights();

    }

    @GetMapping("/seat/info/{flightId}")
    public List<FlightSeatDto> getAllFlightSeatInfoWithFlightAndAirline(@PathVariable int flightId){

        return flightService.getAllFlightSeatInfoWithFlightAndAirline(flightId);
    }


    @GetMapping("/info/table/{airlineId}")
    public List<AirlineInfoResponseDto> getAirlineInfoWithFlightAndSeat(@PathVariable int airlineId){
        return flightService.getAirlineInfoWithFlightAndSeat(airlineId);


    }



    @GetMapping("/staff/{flightId}")
    public FlightStaff getStaffInfoWithFlightId(@PathVariable int flightId){

        return flightService.getStaffInfoWithFlightId(flightId);

    }



    @GetMapping("/employee")
    public List<Employee> getEmployeeBasedOnJobTitle(@RequestParam JobTitle jobTitle){

        return employeeService.getEmployeeBasedOnJobTitle(jobTitle);

    }

    @GetMapping("/info/staff/{airlineId}")
    public List<FlightStaff> getFlightStaffByAirline(@PathVariable int  airlineId){

        return flightService.getFlightStaffByAirline(airlineId);
    }




    @GetMapping("/passenger/info/{airlineId}")
    public List<PassengerResponseDto> getPassengerInfoWithAirlineId(@PathVariable int airlineId){
        return airlineService.getPassengerInfoWithAirlineId(airlineId);
    }



    @GetMapping("/passenger/info/v2/{airlineId}")
    public List<Booking> getPassengerInfoWithAirlineIdV2(@PathVariable int airlineId){
        return airlineService.getPassengerInfoWithAirlineIdV2(airlineId);
    }



    @GetMapping ("/passenger/info/source/date")
    public List<PassengerResponseDto> getPassengerInfoWithSourceDate(@RequestParam String source, @RequestParam LocalDate takeOfDate){
        return flightService.getPassengerInfoWithSourceDate(source, takeOfDate);
    }

    @GetMapping ("/captain/info")
    public CaptainRespDto getCaptainInfoWithFlightId(@Valid @RequestParam String flightNumber){
        return employeeService.getCaptainInfoWithFlightId(flightNumber);
    }


    @GetMapping("/passengers/info/date")
    public List<Passenger> getPassengerInfoWithDate(@Valid @RequestParam LocalDate bookingDate){

        return  bookingService.getPassengerInfoWithDate(bookingDate);
    }

    @GetMapping("/employee/airlineName")
    public List<Employee> getEmployeeDetailsWithAirlineName(@Valid @RequestParam String airlineName){

        return employeeService.getEmployeeDetailsWithAirlineName(airlineName);

    }



    @GetMapping("/seats")
    public List<FlightSeat> getFlightSeatsByAirlineAndSeatType(
            @RequestParam int airlineId,
            @RequestParam SeatType seatType) {

        return flightService.getFlightSeatsByAirlineAndSeatType(airlineId, seatType);
    }


}
