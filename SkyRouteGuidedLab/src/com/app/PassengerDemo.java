package com.app;

import java.util.Scanner;

public class PassengerDemo {
	public static void main(String[] args) {

		Passenger[] passengers = new Passenger[5];
		passengers[0] = new Passenger(101, "John Doe", 30, "USA");
		passengers[1] = new Passenger(102, "Jane Smith", 28, "Canada");
		passengers[2] = new Passenger(103, "Alice Johnson", 35, "UK");

		Flight[] flights = new Flight[4];
		flights[0] = new Flight(301, "New York", "London", "Economy", 7500, 30);
		flights[1] = new Flight(302, "Los Angeles", "Tokyo", "Business", 15000, 20);

		for (int i = 0; i < passengers.length; i++) {
			if (passengers[i] != null) {
				passengers[i].displayPassengerDetails();
			}
		}

		for (int i = 0; i < flights.length; i++) {
			if (flights[i] != null) {
				flights[i].displayFlightDetails();
			}
		}

		System.out.println("Select a passenger by position (0-4): ");
		Scanner sc = new Scanner(System.in);
		int passengerIndex = sc.nextInt();
		System.out.println("Select a flight by position (0-3): ");
		int flightIndex = sc.nextInt();

		System.out.println("Selected Passenger Details:");
		if (passengerIndex >= 0 && passengerIndex < passengers.length && passengers[passengerIndex] != null) {
			passengers[passengerIndex].displayPassengerDetails();
		} else {
			System.out.println("Invalid passenger selection.");
		}
		System.out.println("=====================================");
		System.out.println("Selected Flight Details:");
		if (flightIndex >= 0 && flightIndex < flights.length && flights[flightIndex] != null) {
			flights[flightIndex].displayFlightDetails();
		} else {
			System.out.println("Invalid flight selection.");
		}
	}
}
