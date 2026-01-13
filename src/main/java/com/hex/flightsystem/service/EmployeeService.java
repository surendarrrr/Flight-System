package com.hex.flightsystem.service;


import com.hex.flightsystem.dto.CaptainRespDto;
import com.hex.flightsystem.enums.JobTitle;
import com.hex.flightsystem.model.Employee;
import com.hex.flightsystem.repository.EmployeeRepository;
import com.hex.flightsystem.repository.FlightStaffRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor


public class EmployeeService {


    private final EmployeeRepository employeeRepository;
    private final FlightStaffRepository flightStaffRepository;

    public List<Employee> getEmployeeBasedOnJobTitle(JobTitle jobTitle) {

        return employeeRepository.getEmployeeOnJobTitle(jobTitle);
    }

    public CaptainRespDto getCaptainInfoWithFlightId(@Valid String flightNumber) {

        return employeeRepository.getCaptainInfoWithFlightId(flightNumber);

    }

    public List<Employee> getEmployeeDetailsWithAirlineName(@Valid String airlineName) {

        return flightStaffRepository.getEmployeeDetailsWithAirlineName(airlineName);



    }
}
