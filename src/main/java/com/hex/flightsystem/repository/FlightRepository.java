package com.hex.flightsystem.repository;

import com.hex.flightsystem.model.Flight;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
    Optional<Flight> findByIdAndActiveTrue(int flightId);

    List<Flight> findAllByActiveTrue();
}
