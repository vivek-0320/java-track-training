package com.repository;

import com.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {

	void save(Reservation reservation);

	Optional<Reservation> findById(int reservationId);

	List<Reservation> findAll();

	boolean existsById(int reservationId);
}
