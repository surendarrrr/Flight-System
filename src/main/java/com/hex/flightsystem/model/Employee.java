package com.hex.flightsystem.model;

import com.hex.flightsystem.enums.JobTitle;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private JobTitle jobTitle;

    @Column(nullable = false,  unique = true)
    private String contact;

    private Integer age;

    @OneToOne
    private User user;


}

