package com.service;

import com.model.Flight;
import com.model.Reservation;
import com.repository.FlightRepository;
import com.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements ReservationService {

	private final ReservationRepository reservationRepository;
	private final FlightRepository flightRepository;

	@Autowired
	public ReservationServiceImpl(
			ReservationRepository reservationRepository,
			FlightRepository flightRepository) {
		this.reservationRepository = reservationRepository;
		this.flightRepository = flightRepository;
	}

	@Override
	public Reservation makeReservation(int reservationId, String passengerName, int flightNumber, int seatCount) {
		if (reservationId <= 0) {
			throw new IllegalArgumentException("Reservation ID must be greater than zero.");
		}
		if (passengerName == null || passengerName.isBlank()) {
			throw new IllegalArgumentException("Passenger name must not be blank.");
		}
		if (seatCount <= 0) {
			throw new IllegalArgumentException("Number of seats requested must be greater than zero.");
		}
		if (reservationRepository.existsById(reservationId)) {
			throw new IllegalArgumentException("Reservation ID " + reservationId + " already exists.");
		}

		Flight flight = flightRepository.findByFlightNumber(flightNumber)
				.orElseThrow(() -> new IllegalArgumentException("Flight not found: " + flightNumber));

		if (seatCount > flight.availableSeats()) {
			throw new IllegalStateException(
					"Insufficient seats available on flight " + flightNumber
							+ ". Requested: " + seatCount + ", Available: " + flight.availableSeats());
		}

		double totalAmount = BigDecimal.valueOf(flight.fare())
				.multiply(BigDecimal.valueOf(seatCount))
				.doubleValue();

		Reservation reservation = new Reservation(
				reservationId,
				passengerName.trim(),
				flightNumber,
				seatCount,
				totalAmount);

		flightRepository.update(flight.withAvailableSeats(flight.availableSeats() - seatCount));
		reservationRepository.save(reservation);

		return reservation;
	}

	@Override
	public Optional<Reservation> findReservationById(int reservationId) {
		if (reservationId <= 0) {
			throw new IllegalArgumentException("Reservation ID must be greater than zero.");
		}
		return reservationRepository.findById(reservationId);
	}

	@Override
	public List<Reservation> getAllReservations() {
		return reservationRepository.findAll();
	}
}
