package com.hex.flightsystem.service;


import com.hex.flightsystem.dto.JwtTokenDto;
import com.hex.flightsystem.dto.LoginRespDto;
import com.hex.flightsystem.dto.PassengerRequestDto;
import com.hex.flightsystem.dto.UserReqDto;
import com.hex.flightsystem.enums.Role;
import com.hex.flightsystem.model.Employee;
import com.hex.flightsystem.model.Passenger;
import com.hex.flightsystem.model.User;
import com.hex.flightsystem.repository.EmployeeRepository;
import com.hex.flightsystem.repository.PassengerRepository;
import com.hex.flightsystem.repository.UserRepository;
import com.hex.flightsystem.utility.JwtUtil;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@Service
public class AuthService {


    private final UserRepository userRepository;
    private final PassengerRepository passengerRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmployeeRepository employeeRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public Passenger signUpPassenger(@Valid PassengerRequestDto passengerRequestDto) {
        User user = new User();
        Passenger passenger = new Passenger();

        user.setUsername(passengerRequestDto.username());
        String encodedPassword  = passwordEncoder.encode(passengerRequestDto.password());
        user.setPassword(encodedPassword);
        user.setRole(Role.PASSENGER);

        User userDb = userRepository.save(user);

        passenger.setName(passengerRequestDto.name());
        passenger.setAge(passengerRequestDto.age());
        passenger.setContact(passengerRequestDto.contact());
        passenger.setDateOfRegistration(LocalDate.now());

        passenger.setUser(userDb);

        return passengerRepository.save(passenger);

    }

    public LoginRespDto login(String name) {

        User user = userRepository.findByUsername(name).orElseThrow(()->new UsernameNotFoundException("Username not found"));
        if (user.getRole() == Role.PASSENGER) {

            Passenger passenger = passengerRepository.findByUser(user);
            return new LoginRespDto(passenger.getName(), Role.PASSENGER.toString());

        }
        else{

            Employee employee = employeeRepository.findByUser(user);
            return new LoginRespDto(employee.getName(), Role.EMPLOYEE.toString());
        }


    }

    public JwtTokenDto generateToken(UserReqDto userReqDto) {

        //Step 1: Build Authentication based on username, password
        Authentication authentication
                =  new UsernamePasswordAuthenticationToken(userReqDto.username(),userReqDto.password());

        authenticationManager.authenticate(authentication);

        String token = jwtUtil.generateToken(userReqDto.username());
        Date expiryDate = jwtUtil.extractExpiration(token);
        return new JwtTokenDto(
                userReqDto.username(),
                token,
                expiryDate,
                new Date()
        );

    }
}
