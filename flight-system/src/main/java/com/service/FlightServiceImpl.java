package com.service;

import com.model.Flight;
import com.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {

	private final FlightRepository flightRepository;

	@Autowired
	public FlightServiceImpl(FlightRepository flightRepository) {
		this.flightRepository = flightRepository;
	}

	@Override
	public List<Flight> getAllFlights() {
		return flightRepository.findAll();
	}

	@Override
	public List<Flight> searchFlights(String source, String destination) {
		if (source == null || source.isBlank()) {
			throw new IllegalArgumentException("Source must not be blank.");
		}
		if (destination == null || destination.isBlank()) {
			throw new IllegalArgumentException("Destination must not be blank.");
		}
		return flightRepository.findByRoute(source, destination);
	}

	@Override
	public Optional<Flight> getFlightByNumber(int flightNumber) {
		if (flightNumber <= 0) {
			throw new IllegalArgumentException("Flight number must be greater than zero.");
		}
		return flightRepository.findByFlightNumber(flightNumber);
	}
}
