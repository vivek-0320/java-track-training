package com.flight.system;

import com.config.AppConfig;
import com.model.Flight;
import com.model.Reservation;
import com.service.FlightService;
import com.service.ReservationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SystemApplicationTests {

	private AnnotationConfigApplicationContext context;
	private FlightService flightService;
	private ReservationService reservationService;

	@BeforeEach
	void setUp() {
		context = new AnnotationConfigApplicationContext(AppConfig.class);
		flightService = context.getBean(FlightService.class);
		reservationService = context.getBean(ReservationService.class);
	}

	@AfterEach
	void tearDown() {
		if (context != null) {
			context.close();
		}
	}

	@Test
	void contextLoadsAndSeedsAtLeastFiveSampleFlights() {
		assertNotNull(flightService);
		assertNotNull(reservationService);

		List<Flight> flights = flightService.getAllFlights();
		assertTrue(flights.size() >= 5, "At least five sample flights should be initialized.");
	}

	@Test
	void searchFlightsHandlesValidAndUnknownRoutes() {
		List<Flight> delhiToMumbai = flightService.searchFlights("  delhi ", "MUMBAI");
		assertEquals(2, delhiToMumbai.size());

		List<Flight> unknownRoute = flightService.searchFlights("Delhi", "Tokyo");
		assertTrue(unknownRoute.isEmpty());
	}

	@Test
	void makeValidReservationCalculatesTotalAndReducesAvailableSeats() {
		Flight before = flightService.getFlightByNumber(101).orElseThrow();
		int seatsToBook = 3;

		Reservation reservation = reservationService.makeReservation(1, "Aarav Sharma", 101, seatsToBook);

		assertEquals(1, reservation.reservationId());
		assertEquals("Aarav Sharma", reservation.passengerName());
		assertEquals(101, reservation.flightNumber());
		assertEquals(seatsToBook, reservation.seatCount());
		assertEquals(before.fare() * seatsToBook, reservation.totalAmount(), 0.001);

		Flight after = flightService.getFlightByNumber(101).orElseThrow();
		assertEquals(before.totalSeats(), after.totalSeats());
		assertEquals(before.availableSeats() - seatsToBook, after.availableSeats());
	}

	@Test
	void supportsMultipleReservationsAndLookup() {
		Reservation first = reservationService.makeReservation(10, "Priya Nair", 106, 4);
		Reservation second = reservationService.makeReservation(11, "Rohan Verma", 106, 6);

		assertEquals(2, reservationService.getAllReservations().size());
		assertEquals(Optional.of(first), reservationService.findReservationById(10));
		assertEquals(Optional.of(second), reservationService.findReservationById(11));
		assertTrue(reservationService.findReservationById(999).isEmpty());

		Flight flight106 = flightService.getFlightByNumber(106).orElseThrow();
		assertEquals(0, flight106.availableSeats());
	}

	@Test
	void failedReservationsDoNotReduceAvailableSeats() {
		reservationService.makeReservation(1, "Existing Passenger", 106, 4);
		int availableBeforeFailures = flightService.getFlightByNumber(106).orElseThrow().availableSeats();
		assertEquals(6, availableBeforeFailures);

		assertThrows(IllegalArgumentException.class,
				() -> reservationService.makeReservation(2, "Jane Doe", 9999, 2));

		assertThrows(IllegalArgumentException.class,
				() -> reservationService.makeReservation(3, "Jane Doe", 106, 0));

		assertThrows(IllegalArgumentException.class,
				() -> reservationService.makeReservation(4, "Jane Doe", 106, -2));

		assertThrows(IllegalStateException.class,
				() -> reservationService.makeReservation(5, "Jane Doe", 106, 7));

		assertThrows(IllegalArgumentException.class,
				() -> reservationService.makeReservation(1, "Duplicate ID", 106, 1));

		assertThrows(IllegalArgumentException.class,
				() -> reservationService.makeReservation(6, "   ", 106, 1));

		int availableAfterFailures = flightService.getFlightByNumber(106).orElseThrow().availableSeats();
		assertEquals(availableBeforeFailures, availableAfterFailures);
		assertEquals(1, reservationService.getAllReservations().size());
	}
}
