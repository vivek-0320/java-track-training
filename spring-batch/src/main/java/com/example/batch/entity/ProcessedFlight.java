package com.example.batch.entity;

import java.time.LocalTime;

public record ProcessedFlight (
    String flightNumber,
    String airline,
    String source,
    String destination,
    Double baseFare,
    LocalTime departureTime
) {}
