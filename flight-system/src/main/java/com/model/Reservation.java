package com.model;

public record Reservation(
		int reservationId,
		String passengerName,
		int flightNumber,
		int seatCount,
		double totalAmount) {

	public Reservation {
		if (reservationId <= 0) {
			throw new IllegalArgumentException("Reservation ID must be greater than zero.");
		}
		if (passengerName == null || passengerName.isBlank()) {
			throw new IllegalArgumentException("Passenger name must not be blank.");
		}
		if (flightNumber <= 0) {
			throw new IllegalArgumentException("Flight number must be greater than zero.");
		}
		if (seatCount <= 0) {
			throw new IllegalArgumentException("Seat count must be greater than zero.");
		}
		if (totalAmount < 0) {
			throw new IllegalArgumentException("Total amount must not be negative.");
		}
	}
}
