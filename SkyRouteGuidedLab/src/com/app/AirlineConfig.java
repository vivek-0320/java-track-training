package com.app;

public class AirlineConfig {
	
	private static String airlineName;
	private static String supportNumber;
	private static double bookingFee;
	
	static {
		airlineName = "SkyRoute Airlines";
		supportNumber = "+1-800-555-1234";
		bookingFee = 250.00;
		System.out.println("Airline Configuration Initialized:");
	}
	
	public static void displayAirlineConfig() {
		System.out.println("================ Airline Configuration ==================");
		System.out.println("Airline Name: " + airlineName);
		System.out.println("Support Number: " + supportNumber);
		System.out.println("Booking Fee: Rs. " + bookingFee);
		System.out.println("=========================================================");
	}
}
