package com.hex.flightsystem.repository;

import com.hex.flightsystem.dto.PassengerResponseDto;
import com.hex.flightsystem.model.Flight;
import com.hex.flightsystem.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule,Long> {

    @Query("""
select s from Schedule s
join s.flight f
where s.source=?1
""")
    List<Schedule> getFlightsBySource(String source);



    @Query("""
select new com.hex.flightsystem.dto.PassengerResponseDto(p.id, p.name, p.dateOfRegistration, p.contact, b.bookingDate, f.flightNumber, a.name)
from Schedule s
join s.flight f
join f.airline a
join Booking b on b.flight = f
join b.passenger p
where s.source =?1 and s.takeOfDate=?2
""")

    List<PassengerResponseDto> getPassengerInfoWithSourceDate(String source, LocalDate takeOfDate);
}
