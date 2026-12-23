package com.app;

public class Flight {

	private int flightNumber;
	private String origin;
	private String destination;
	private String cabinClass;
	private double baseFare;
	private int availableSeats;
	
	public Flight(int flightNumber, String origin, String destination, String cabinClass, double baseFare,
			int availableSeats) {
		super();
		this.flightNumber = flightNumber;
		this.origin = origin;
		this.destination = destination;
		this.cabinClass = cabinClass;
		this.baseFare = baseFare;
		this.availableSeats = availableSeats;
	}
	
	public void displayFlightDetails() {
		System.out.println("===================== Flight Details ====================");
		System.out.println("Flight Number: " + flightNumber);
		System.out.println("Origin: " + origin);
		System.out.println("Destination: " + destination);
		System.out.println("Cabin Class: " + cabinClass);
		System.out.println("Base Fare: Rs. " + baseFare);
		System.out.println("Available Seats: " + availableSeats);
		System.out.println("=========================================================");
	}
	
	public boolean hasAvailableSeats() {
		return availableSeats > 0;
	}

	public boolean decrementAvailableSeats() {
		if (!hasAvailableSeats()) {
			return false;
		}
		availableSeats--;
		return true;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}

	public int getFlightNumber() {
		return flightNumber;
	}

	public String getOrigin() {
		return origin;
	}

	public String getDestination() {
		return destination;
	}

	public double getBaseFare() {
		return baseFare;
	}

	public String getCabinClass() {
		return cabinClass;
	}
}