package com.hex.flightsystem.repository;

import com.hex.flightsystem.enums.SeatType;
import com.hex.flightsystem.model.FlightSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlightSeatRepository extends JpaRepository<FlightSeat,Long> {
    //List<FlightSeat> findByFlightId(int flight_id);

    List<FlightSeat> findByFlightIdAndFlightActiveTrue(int flightId);



    @Query("""
select fs from FlightSeat fs
join fs.flight f
join f.airline a
where a.id =?1 and fs.seatType=?2


""")
    List<FlightSeat> getFlightSeatsByAirlineAndSeatType(int airlineId, SeatType seatType);
}
