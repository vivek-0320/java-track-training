package com.model;

import java.time.LocalDateTime;
import java.util.Objects;

public record Flight(
		int flightNumber,
		String airline,
		String source,
		String destination,
		LocalDateTime departureTime,
		int totalSeats,
		int availableSeats,
		double fare) {

	public Flight {
		if (flightNumber <= 0) {
			throw new IllegalArgumentException("Flight number must be greater than zero.");
		}
		if (airline == null || airline.isBlank()) {
			throw new IllegalArgumentException("Airline must not be blank.");
		}
		if (source == null || source.isBlank()) {
			throw new IllegalArgumentException("Source must not be blank.");
		}
		if (destination == null || destination.isBlank()) {
			throw new IllegalArgumentException("Destination must not be blank.");
		}
		Objects.requireNonNull(departureTime, "Departure time must not be null.");
		if (totalSeats <= 0) {
			throw new IllegalArgumentException("Total seats must be greater than zero.");
		}
		if (availableSeats < 0 || availableSeats > totalSeats) {
			throw new IllegalArgumentException("Available seats must be between 0 and total seats.");
		}
		if (fare < 0) {
			throw new IllegalArgumentException("Fare must not be negative.");
		}
	}

	public Flight(
			int flightNumber,
			String airline,
			String source,
			String destination,
			LocalDateTime departureTime,
			int totalSeats,
			double fare) {
		this(flightNumber, airline, source, destination, departureTime, totalSeats, totalSeats, fare);
	}

	public Flight withAvailableSeats(int updatedAvailableSeats) {
		return new Flight(
				flightNumber,
				airline,
				source,
				destination,
				departureTime,
				totalSeats,
				updatedAvailableSeats,
				fare);
	}
}
