package com.hex.flightsystem.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor

    @Entity
    @Table(name = "passenger")
    public class Passenger{
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(nullable = false)
        private String name;

        private Integer age;

        @Column(nullable = false, unique = true)
        private String contact;

        @Column(name ="date_of_registration")
        private LocalDate dateOfRegistration;


    @OneToOne
    private User user;

    }

