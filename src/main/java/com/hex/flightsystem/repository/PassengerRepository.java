package com.hex.flightsystem.repository;

import com.hex.flightsystem.model.Passenger;
import com.hex.flightsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger,Integer> {
    Passenger findByUser(User user);
}
