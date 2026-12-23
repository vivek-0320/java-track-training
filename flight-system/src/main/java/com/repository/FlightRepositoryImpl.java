package com.repository;

import com.model.Flight;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
public class FlightRepositoryImpl implements FlightRepository {

	private final List<Flight> flights = new ArrayList<>();

	public FlightRepositoryImpl() {
		seedSampleFlights();
	}

	private void seedSampleFlights() {
		flights.addAll(List.of(
				new Flight(101, "IndiGo", "Delhi", "Mumbai", LocalDateTime.of(2026, 12, 15, 8, 30), 120, 5200.00),
				new Flight(102, "Air India", "Delhi", "Mumbai", LocalDateTime.of(2026, 12, 15, 14, 15), 90, 6450.00),
				new Flight(103, "Vistara", "Bengaluru", "Delhi", LocalDateTime.of(2026, 12, 16, 6, 45), 150, 7100.00),
				new Flight(104, "Akasa Air", "Mumbai", "Bengaluru", LocalDateTime.of(2026, 12, 16, 11, 20), 80, 4800.00),
				new Flight(105, "IndiGo", "Chennai", "Hyderabad", LocalDateTime.of(2026, 12, 17, 17, 0), 60, 3500.00),
				new Flight(106, "Air India", "Hyderabad", "Pune", LocalDateTime.of(2026, 12, 18, 9, 10), 10, 4200.00)));
	}

	@Override
	public List<Flight> findAll() {
		return List.copyOf(flights);
	}

	@Override
	public Optional<Flight> findByFlightNumber(int flightNumber) {
		return flights.stream()
				.filter(flight -> flight.flightNumber() == flightNumber)
				.findFirst();
	}

	@Override
	public List<Flight> findByRoute(String source, String destination) {
		if (source == null || destination == null) {
			return List.of();
		}
		String normalizedSource = source.trim();
		String normalizedDestination = destination.trim();
		return flights.stream()
				.filter(flight -> flight.source().equalsIgnoreCase(normalizedSource)
						&& flight.destination().equalsIgnoreCase(normalizedDestination))
				.toList();
	}

	@Override
	public void update(Flight updatedFlight) {
		Objects.requireNonNull(updatedFlight, "Updated flight must not be null.");
		for (int i = 0; i < flights.size(); i++) {
			if (flights.get(i).flightNumber() == updatedFlight.flightNumber()) {
				flights.set(i, updatedFlight);
				return;
			}
		}
		throw new IllegalArgumentException("Flight not found with flight number: " + updatedFlight.flightNumber());
	}
}
