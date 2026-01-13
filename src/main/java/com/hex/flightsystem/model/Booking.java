package com.hex.flightsystem.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Integer id;

    @ManyToOne
    private Passenger passenger;

    @ManyToOne
    private Flight flight;

    @CreatedDate
    private LocalDate bookingDate;

    @Column(name = "actual_cost_paid")
    private double actualCostPaid;

    @Column(name = "discount_coupon")
    private String discountCoupon;

}
