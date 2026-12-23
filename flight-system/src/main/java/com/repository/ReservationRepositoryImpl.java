package com.repository;

import com.model.Reservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
public class ReservationRepositoryImpl implements ReservationRepository {

	private final List<Reservation> reservations = new ArrayList<>();

	@Override
	public void save(Reservation reservation) {
		Objects.requireNonNull(reservation, "Reservation must not be null.");
		reservations.add(reservation);
	}

	@Override
	public Optional<Reservation> findById(int reservationId) {
		return reservations.stream()
				.filter(reservation -> reservation.reservationId() == reservationId)
				.findFirst();
	}

	@Override
	public List<Reservation> findAll() {
		return List.copyOf(reservations);
	}

	@Override
	public boolean existsById(int reservationId) {
		return reservations.stream()
				.anyMatch(reservation -> reservation.reservationId() == reservationId);
	}
}
