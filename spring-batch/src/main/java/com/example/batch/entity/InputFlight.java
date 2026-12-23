package com.example.batch.entity;

public record InputFlight(
        String flightNumber,
        String airline,
        String source,
        String destination,
        Double baseFare,
        String time
) {
}