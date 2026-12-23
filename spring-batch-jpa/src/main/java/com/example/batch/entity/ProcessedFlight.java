package com.example.batch.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "flights_jpa")
public class ProcessedFlight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "flight_number")
    private String flightNumber;

    private String airline;

    private String source;

    private String destination;

    @Column(name = "base_fare")
    private Double baseFare;

    @Column(name = "departure_time")
    private LocalTime departureTime;
}

