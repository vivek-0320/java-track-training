package com.service;

import com.model.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightService {

	List<Flight> getAllFlights();

	List<Flight> searchFlights(String source, String destination);

	Optional<Flight> getFlightByNumber(int flightNumber);
}
