package com.app;

public class Main {

	public static void main(String[] args) {

		Passenger p1 = new Passenger(101, "John Doe", 30, "USA");
		Passenger p2 = p1;
		Passenger p3 = new Passenger(102, "Jane Smith", 28, "Canada");
		System.out.println("p1 == p2: " + (p1 == p2)); // true
		System.out.println("p1 == p3: " + (p1 == p3)); // false
		p1 = null;
		// p2 still refers to the original Passenger object, so it is still reachable
		p2 = null;
		// Now both p1 and p2 are null, and the original Passenger object is eligible for garbage collection
		Flight flight = new Flight(301, "New York", "London", "Economy", 7500, 30);
		Reservation reservation = new Reservation(201, p3, flight, "Confirmed");
		p3 = null; // The Passenger object is still reachable through the Reservation object

	}

}
