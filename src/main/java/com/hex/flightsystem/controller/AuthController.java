package com.hex.flightsystem.controller;


import com.hex.flightsystem.dto.JwtTokenDto;
import com.hex.flightsystem.dto.LoginRespDto;
import com.hex.flightsystem.dto.PassengerRequestDto;
import com.hex.flightsystem.dto.UserReqDto;
import com.hex.flightsystem.model.Passenger;
import com.hex.flightsystem.model.User;
import com.hex.flightsystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/passenger/sign-up")
    public Passenger signUpPassenger(@Valid @RequestBody PassengerRequestDto passengerRequestDto) {

        return authService.signUpPassenger(passengerRequestDto);



    }


    @GetMapping("/login")
    public LoginRespDto login(Principal principal){
        return authService.login(principal.getName());
    }

    @PostMapping("/generate/token")
    public JwtTokenDto generateToken(@RequestBody UserReqDto userReqDto){
        return authService.generateToken(userReqDto);
    }


}
