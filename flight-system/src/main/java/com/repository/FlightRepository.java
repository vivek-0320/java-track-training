package com.repository;

import com.model.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightRepository {

	List<Flight> findAll();

	Optional<Flight> findByFlightNumber(int flightNumber);

	List<Flight> findByRoute(String source, String destination);

	void update(Flight flight);
}
