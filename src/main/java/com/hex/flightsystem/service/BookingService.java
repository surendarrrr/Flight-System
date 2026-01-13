package com.hex.flightsystem.service;

import com.hex.flightsystem.model.Passenger;
import com.hex.flightsystem.repository.BookingRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Service
public class BookingService {


    private final BookingRepository bookingRepository;

    public List<Passenger> getPassengerInfoWithDate(@Valid LocalDate bookingDate) {

        return bookingRepository.getPassengerInfoWithDate(bookingDate);

    }
}
