package com.app;

import java.util.Scanner;

public class FlightReservationApp {

	private static final String VALID_COUPON = "XTRA10";
	private static final int RESERVATION_ID = 201;

	public static void main(String[] args) {
		AirlineConfig.displayAirlineConfig();

		Passenger[] passengers = new Passenger[5];
		passengers[0] = new Passenger(101, "John Doe", 30, "USA");
		passengers[1] = new Passenger(102, "Jane Smith", 28, "Canada");
		passengers[2] = new Passenger(103, "Alice Johnson", 35, "UK");

		Flight[] flights = new Flight[4];
		flights[0] = new Flight(301, "New York", "London", "Economy", 7500, 30);
		flights[1] = new Flight(302, "Los Angeles", "Tokyo", "Business", 15000, 20);

		Reservation[] reservations = new Reservation[5];

		displayPassengers(passengers);
		displayFlights(flights);

		Scanner sc = new Scanner(System.in);
		int passengerIndex = readInt(sc, "Select a passenger by position (0-4): ");
		int flightIndex = readInt(sc, "Select a flight by position (0-3): ");
		int baggageCount = readInt(sc, "Enter baggage count: ");

		if (!validateSelection(passengers, passengerIndex, flights, flightIndex)) {
			System.out.println("Booking failed: invalid passenger or flight selection.");
			sc.close();
			return;
		}

		if (baggageCount < 0) {
			System.out.println("Booking failed: baggage count cannot be negative.");
			sc.close();
			return;
		}

		Passenger passenger = passengers[passengerIndex];
		Flight flight = flights[flightIndex];

		if (!flight.hasAvailableSeats()) {
			System.out.println("Booking failed: the selected flight has no available seats.");
			sc.close();
			return;
		}

		boolean promoApplied = false;
		System.out.print("Do you have a promotion code? (yes/no): ");
		String promoResponse = sc.next().trim();
		if (promoResponse.equalsIgnoreCase("yes")) {
			System.out.print("Enter promotion code: ");
			String code = sc.next().trim();
			promoApplied = VALID_COUPON.equals(code);
			if (!promoApplied) {
				System.out.println("Invalid promotion code. No discount will be applied.");
			}
		}

		FareCalculator fareCalculator = new FareCalculator();
		double totalFare = fareCalculator.calculateTotalFare(flight.getBaseFare(), baggageCount, promoApplied);

		int reservationSlot = findNextAvailableSlot(reservations);
		if (reservationSlot == -1) {
			System.out.println("Booking failed: no reservation slot is available.");
			sc.close();
			return;
		}

		if (!flight.decrementAvailableSeats()) {
			System.out.println("Booking failed: the selected flight has no available seats.");
			sc.close();
			return;
		}
		Reservation reservation = new Reservation(RESERVATION_ID, passenger, flight, "Confirmed");
		reservations[reservationSlot] = reservation;

		System.out.println("================ Booking Confirmed =====================");
		System.out.println("Reservation ID: " + reservation.getReservationId());
		System.out.println("Passenger Name: " + passenger.getFullName());
		System.out.println("Flight Number: " + flight.getFlightNumber());
		System.out.println("Route: " + flight.getOrigin() + " to " + flight.getDestination());
		System.out.printf("Total Fare: Rs. %.2f%n", totalFare);
		System.out.println("=========================================================");
		reservation.displayReservationDetails();
		Reservation.displayConfirmedReservationCount();

		sc.close();
	}

	private static void displayPassengers(Passenger[] passengers) {
		System.out.println("================ Passenger Choices =====================");
		for (int i = 0; i < passengers.length; i++) {
			if (passengers[i] != null) {
				System.out.println("[" + i + "]");
				passengers[i].displayPassengerDetails();
			}
		}
	}

	private static void displayFlights(Flight[] flights) {
		System.out.println("=================== Flight Choices ======================");
		for (int i = 0; i < flights.length; i++) {
			if (flights[i] != null) {
				System.out.println("[" + i + "]");
				flights[i].displayFlightDetails();
			}
		}
	}

	private static boolean validateSelection(Passenger[] passengers, int passengerIndex,
			Flight[] flights, int flightIndex) {
		boolean validPassenger = passengerIndex >= 0 && passengerIndex < passengers.length
				&& passengers[passengerIndex] != null;
		boolean validFlight = flightIndex >= 0 && flightIndex < flights.length
				&& flights[flightIndex] != null;

		if (!validPassenger) {
			System.out.println("Invalid passenger selection.");
		}
		if (!validFlight) {
			System.out.println("Invalid flight selection.");
		}
		return validPassenger && validFlight;
	}

	private static int findNextAvailableSlot(Reservation[] reservations) {
		for (int i = 0; i < reservations.length; i++) {
			if (reservations[i] == null) {
				return i;
			}
		}
		return -1;
	}

	private static int readInt(Scanner sc, String prompt) {
		System.out.print(prompt);
		while (!sc.hasNextInt()) {
			sc.next();
			System.out.print("Please enter a valid number: ");
		}
		return sc.nextInt();
	}
}