package com.hex.flightsystem.repository;

import com.hex.flightsystem.dto.CaptainRespDto;
import com.hex.flightsystem.enums.JobTitle;
import com.hex.flightsystem.model.Employee;
import com.hex.flightsystem.model.User;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    @Query("select e from Employee e where e.jobTitle = ?1")
    List<Employee> getEmployeeOnJobTitle(JobTitle jobTitle);

    Employee findByUser(User user);



@Query("""
select new com.hex.flightsystem.dto.CaptainRespDto(e.name, e.age)
from FlightStaff fs
join fs.flight f
join fs.captain e
where f.flightNumber = ?1
""")
    CaptainRespDto getCaptainInfoWithFlightId(@Valid String flightNumber);
}
