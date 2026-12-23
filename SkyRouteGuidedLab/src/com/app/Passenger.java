package com.app;

public class Passenger {
	
	private int passengerId;
	private String fullName;
	private int age;
	private String passportCountry;
	
	public Passenger(int passengerId, String fullName, int age, String passportCountry) {
		super();
		this.passengerId = passengerId;
		this.fullName = fullName;
		this.age = age;
		this.passportCountry = passportCountry;
	}
	
	public void displayPassengerDetails() {
		System.out.println("================ Passenger Details =====================");
		System.out.println("Passenger ID: " + passengerId);
		System.out.println("Full Name: " + fullName);
		System.out.println("Age: " + age);
		System.out.println("Passport Country: " + passportCountry);
		System.out.println("=========================================================");
	}

	public String getFullName() {
		return fullName;
	}
}