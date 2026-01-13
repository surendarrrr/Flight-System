package com.hex.flightsystem.repository;

import com.hex.flightsystem.model.Employee;
import com.hex.flightsystem.model.FlightStaff;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlightStaffRepository extends JpaRepository<FlightStaff, Long> {

    @Query("""
    select fs from FlightStaff fs
    join fs.flight f
    where f.id =?1
""")
    FlightStaff getFlightStaffInfoWithFlightId(int flightId);


    @Query("""
select fs from FlightStaff fs
join fs.flight f
join f.airline a
where a.id =?1
""")
    List<FlightStaff> getFlightStaffByAirline(int airlineId);




    @Query("""
select c from FlightStaff fs
join fs.captain c
join fs.asstCaptain ac
join fs.flight f
join f.airline a
where a.name=?1
""")

    List<Employee> getEmployeeDetailsWithAirlineName(@Valid String airlineName);
}
