package com.app;

public class Reservation {

	private int reservationId;
	private Passenger passenger;
	private Flight flight;
	private String reservationStatus;
	
	private static int totalReservationObjects = 0;
	private static int confirmedReservationCount = 0;
	
	public Reservation(int reservationId, Passenger passenger, Flight flight, String reservationStatus) {
		super();
		this.reservationId = reservationId;
		this.passenger = passenger;
		this.flight = flight;
		this.reservationStatus = reservationStatus;
		totalReservationObjects++;
		if ("Confirmed".equalsIgnoreCase(reservationStatus)) {
			confirmedReservationCount++;
		}
	}
	
	public void displayReservationDetails() {
		System.out.println("================ Reservation Details ====================");
		System.out.println("Reservation ID: " + reservationId);
		passenger.displayPassengerDetails();
		flight.displayFlightDetails();
		System.out.println("Reservation Status: " + reservationStatus);
		System.out.println("=========================================================");
	}
	
	public static void displayReservationObjectCount() {
		System.out.println("Total Reservation Objects Created: " + totalReservationObjects);
	}

	public static int getConfirmedReservationCount() {
		return confirmedReservationCount;
	}

	public static void displayConfirmedReservationCount() {
		System.out.println("Confirmed Reservation Count: " + confirmedReservationCount);
	}

	public int getReservationId() {
		return reservationId;
	}

	public Passenger getPassenger() {
		return passenger;
	}

	public Flight getFlight() {
		return flight;
	}

	public String getReservationStatus() {
		return reservationStatus;
	}
}