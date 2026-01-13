package com.hex.flightsystem.repository;

import com.hex.flightsystem.dto.AirlineInfoResponseDto;
import com.hex.flightsystem.model.Airline;
import com.hex.flightsystem.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AirlineRepository extends JpaRepository<Airline, Integer> {

@Query("""
        select new com.hex.flightsystem.dto.AirlineInfoResponseDto(a.id, a.name, f.numberOfSeats, f.flightNumber, fs.price, fs.seatNumber)
        from FlightSeat fs
        join fs.flight f
        join f.airline a
        where a.id=?1
""")
    public List<AirlineInfoResponseDto> getAirlineInfoWithFlightAndSeat(int airlineId);


}
