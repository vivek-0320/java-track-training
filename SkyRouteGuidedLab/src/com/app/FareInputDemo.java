package com.app;

import java.util.Scanner;

public class FareInputDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Passenger Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Passenger Age: ");
		int age = sc.nextInt();

		if (age < 0 || age > 100) {
			System.out.println("Outcome: Not Eligible - Invalid age (must be between 0 and 100).");
			sc.close();
			return;
		}

		String ageCategory;
		if (age <= 1) {
			ageCategory = "Infant";
		} else if (age <= 11) {
			ageCategory = "Child";
		} else {
			ageCategory = "Adult";
		}

		System.out.print("Enter Cabin Class\n(1 -> Economy | 2 -> Premium Economy | 3 -> Business) : ");
		int cabin = sc.nextInt();

		System.out.print("Enter Baggage count: ");
		int bagCount = sc.nextInt();
		sc.nextLine();

		final String validCoupon = "XTRA10";
		System.out.print("Do you have a Promotion Code ? : ");
		String code = sc.nextLine();

		System.out.print("Do you have the required travel document? (yes/no): ");
		String docInput = sc.nextLine().trim();

		boolean canProceed = docInput.equalsIgnoreCase("yes");

		double baseFare = 0.0;
		String cabinClass = "";

		if (cabin == 1) {
			baseFare = 5000;
			cabinClass = "Economy";
		} else if (cabin == 2) {
			baseFare = 8000;
			cabinClass = "Premium Economy";
		} else if (cabin == 3) {
			baseFare = 15000;
			cabinClass = "Business";
		} else {
			System.out.println("Wrong Cabin Selected");
			sc.close();
			return;
		}

		if (bagCount < 0) {
			System.out.println("Invalid Bag Count");
			sc.close();
			return;
		}

		System.out.println("====================");
		if (!canProceed) {
			System.out.println("Passenger Name : " + name);
			System.out.println("Passenger Type : " + ageCategory);
			System.out.println("Outcome        : Not Eligible - Required travel document is missing.");
			sc.close();
			return;
		}

		double discountAmount = 0.0;
		boolean discountApplied = false;
		if (code != null && validCoupon.equals(code)) {
			discountAmount = baseFare * 0.1;
			discountApplied = true;
		}

		int additionalBags = Math.max(0, bagCount - 1);
		double baggageCharge = additionalBags * 1000;
		double bookingFee = 250;
		double totalFare = baseFare - discountAmount + baggageCharge + bookingFee;

		String line = "====================================================";
		String dash = "----------------------------------------------------";

		System.out.println("\n" + line);
		System.out.println("                 BOOKING SUMMARY                    ");
		System.out.println(line);
		System.out.printf("%-18s : %s%n", "Status", "ELIGIBLE (Age & document verified)");
		System.out.printf("%-18s : %s%n", "Passenger Name", name);
		System.out.printf("%-18s : %s%n", "Passenger Type", ageCategory);
		System.out.printf("%-18s : %s%n", "Cabin Class", cabinClass);

		System.out.println(dash);
		System.out.println("                   FARE BREAKDOWN                   ");
		System.out.println(dash);
		System.out.printf("%-32s   Rs. %10.2f%n", cabinClass + " Base Fare", baseFare);
		if (discountApplied) {
			System.out.printf("%-32s - Rs. %10.2f%n", "Promotion Discount (" + validCoupon + ")", discountAmount);
		}
		System.out.printf("%-32s + Rs. %10.2f%n", "Extra Baggage (" + additionalBags + " bags)", baggageCharge);
		System.out.printf("%-32s + Rs. %10.2f%n", "Booking Fee", bookingFee);

		System.out.println(dash);
		System.out.printf("%-32s   Rs. %10.2f%n", "TOTAL FARE", totalFare);
		System.out.println(line);

		sc.close();
	}

}