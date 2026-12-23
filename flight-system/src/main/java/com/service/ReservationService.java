package com.service;

import com.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationService {

	Reservation makeReservation(int reservationId, String passengerName, int flightNumber, int seatCount);

	Optional<Reservation> findReservationById(int reservationId);

	List<Reservation> getAllReservations();
}
