package com.app;

public class FareCalculator {

	public double getBaseFare(String cabinClass) {
		switch (cabinClass) {
		case "Economy":
			return 5000;
		case "Premium Economy":
			return 8000;
		case "Business":
			return 15000;
		default:
			System.out.println("Invalid cabin class");
			return 0;
		}
	}

	public double calculateTotalFare(double baseFare, int baggageCount, boolean promoApplied) {
		double discountAmount = 0.0;
		if (promoApplied) {
			discountAmount = baseFare * 0.1; // 10% discount
		}

		int additionalBags = Math.max(0, baggageCount - 1);
		double baggageCharge = additionalBags * 1000;
		double bookingFee = 250;

		return baseFare - discountAmount + baggageCharge + bookingFee;
	}

	public double calculateTotalFare(double baseFare, int baggageCount) {
		int additionalBags = Math.max(0, baggageCount - 1);
		double baggageCharge = additionalBags * 1000;
		double bookingFee = 250;

		return baseFare + baggageCharge + bookingFee;
	}

}
