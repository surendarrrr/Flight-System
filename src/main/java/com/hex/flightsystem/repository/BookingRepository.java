package com.hex.flightsystem.repository;

import com.hex.flightsystem.dto.PassengerResponseDto;
import com.hex.flightsystem.model.Booking;
import com.hex.flightsystem.model.Passenger;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {


    @Query("""
select new com.hex.flightsystem.dto.PassengerResponseDto(p.id, p.name, p.dateOfRegistration, p.contact, b.bookingDate, f.flightNumber, a.name)
from Booking b
join b.flight f
join b.passenger p
join f.airline a
where a.id = ?1
""")

    List<PassengerResponseDto> getPassengerInfoWithAirlineId(int airlineId);

    List<Booking> findByFlightAirlineId(int airlineId);


@Query("""
select b.passenger p from Booking b
where b.bookingDate=?1
""")
    List<Passenger> getPassengerInfoWithDate(@Valid LocalDate bookingDate);
}
