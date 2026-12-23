package com.flight.system;

import com.config.AppConfig;
import com.model.Flight;
import com.model.Reservation;
import com.service.FlightService;
import com.service.ReservationService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class SystemApplication {

	private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

	private static final String MENU = """

			========== FLIGHT RESERVATION SYSTEM ==========
			1. View all flights
			2. Search flights by route
			3. Book a flight
			4. Find reservation by ID
			5. View all reservations
			6. Exit
			Enter choice:\s""";

	public static void main(String[] args) {
		try (var context = new AnnotationConfigApplicationContext(AppConfig.class);
				var scanner = new Scanner(System.in)) {

			FlightService flightService = context.getBean(FlightService.class);
			ReservationService reservationService = context.getBean(ReservationService.class);

			boolean running = true;
			while (running) {
				System.out.print(MENU);
				int choice = readInt(scanner, null);

				switch (choice) {
					case 1 -> displayFlights(flightService.getAllFlights());
					case 2 -> handleSearchFlights(scanner, flightService);
					case 3 -> handleBookFlight(scanner, reservationService);
					case 4 -> handleFindReservation(scanner, reservationService);
					case 5 -> displayReservations(reservationService.getAllReservations());
					case 6 -> {
						System.out.println("Exiting Flight Reservation System. Goodbye!");
						running = false;
					}
					default -> System.out.println("Invalid choice. Please enter a number between 1 and 6.");
				}
			}
		}
	}

	private static void handleSearchFlights(Scanner scanner, FlightService flightService) {
		String source = readNonBlankString(scanner, "Enter source city: ");
		String destination = readNonBlankString(scanner, "Enter destination city: ");
		try {
			List<Flight> matches = flightService.searchFlights(source, destination);
			displayFlights(matches);
		} catch (IllegalArgumentException ex) {
			System.out.println("Search failed: " + ex.getMessage());
		}
	}

	private static void handleBookFlight(Scanner scanner, ReservationService reservationService) {
		int reservationId = readInt(scanner, "Enter reservation ID: ");
		String passengerName = readNonBlankString(scanner, "Enter passenger name: ");
		int flightNumber = readInt(scanner, "Enter flight number: ");
		int seatCount = readInt(scanner, "Enter number of seats: ");

		try {
			Reservation reservation = reservationService.makeReservation(
					reservationId,
					passengerName,
					flightNumber,
					seatCount);
			System.out.println("\nReservation confirmed successfully!");
			displayReservations(List.of(reservation));
		} catch (IllegalArgumentException | IllegalStateException ex) {
			System.out.println("Reservation failed: " + ex.getMessage());
		}
	}

	private static void handleFindReservation(Scanner scanner, ReservationService reservationService) {
		int reservationId = readInt(scanner, "Enter reservation ID: ");
		try {
			reservationService.findReservationById(reservationId)
					.ifPresentOrElse(
							reservation -> displayReservations(List.of(reservation)),
							() -> System.out.println("Reservation not found with ID: " + reservationId));
		} catch (IllegalArgumentException ex) {
			System.out.println("Lookup failed: " + ex.getMessage());
		}
	}

	private static void displayFlights(List<Flight> flights) {
		if (flights.isEmpty()) {
			System.out.println("\n--- No flights found ---");
			return;
		}
		System.out.printf("%n%-10s | %-12s | %-12s | %-12s | %-16s | %-11s | %-15s | %-10s%n",
				"Flight No", "Airline", "Source", "Destination", "Departure", "Total Seats", "Available Seats", "Fare");
		System.out.println("-".repeat(115));
		for (Flight flight : flights) {
			System.out.printf("%-10d | %-12s | %-12s | %-12s | %-16s | %-11d | %-15d | %-10.2f%n",
					flight.flightNumber(),
					flight.airline(),
					flight.source(),
					flight.destination(),
					flight.departureTime().format(DATE_TIME_FORMATTER),
					flight.totalSeats(),
					flight.availableSeats(),
					flight.fare());
		}
	}

	private static void displayReservations(List<Reservation> reservations) {
		if (reservations.isEmpty()) {
			System.out.println("\n--- No reservations found ---");
			return;
		}
		System.out.printf("%n%-14s | %-20s | %-13s | %-10s | %-12s%n",
				"Reservation ID", "Passenger Name", "Flight Number", "Seats", "Total Amount");
		System.out.println("-".repeat(80));
		for (Reservation reservation : reservations) {
			System.out.printf("%-14d | %-20s | %-13d | %-10d | %-12.2f%n",
					reservation.reservationId(),
					reservation.passengerName(),
					reservation.flightNumber(),
					reservation.seatCount(),
					reservation.totalAmount());
		}
	}

	private static int readInt(Scanner scanner, String prompt) {
		while (true) {
			if (prompt != null) {
				System.out.print(prompt);
			}
			String line = scanner.nextLine().trim();
			try {
				return Integer.parseInt(line);
			} catch (NumberFormatException ex) {
				System.out.print("Invalid number. Please enter a valid integer: ");
			}
		}
	}

	private static String readNonBlankString(Scanner scanner, String prompt) {
		while (true) {
			System.out.print(prompt);
			String input = scanner.nextLine().trim();
			if (!input.isBlank()) {
				return input;
			}
			System.out.println("Input must not be blank. Please try again.");
		}
	}
}
