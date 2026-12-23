package com.day1;

import java.util.Scanner;

public class Br1 {
	/**
	 * @param args
	 */
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("===== Insurance Registration ======");
		System.out.println("Enter Customer Name ");
		String customerName = scanner.nextLine();
		System.out.println("Enter Customer Email ");
		String customerEmail = scanner.nextLine();
		System.out.println("Enter Customer Mobile Number ");
		String customerMobile = scanner.nextLine();
		System.out.println("Enter Customer Age ");
		while (!scanner.hasNextInt()) {
			System.out.println("Invalid input. Please enter a valid age.");
			scanner.next(); 
		}
		int age = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter Customer City ");
		String customerCity = scanner.nextLine();
		
		System.out.println("Enter Coverage Amount (500000 /1000000/ 1500000) : ");
		int coverageAmount = scanner.nextInt();
		System.out.println("Enter Policy term (1 /2/ 3 Years) : ");
		int policyTerm = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter Policy Type (Individual / Family / Senior Citizen) : ");
		String policyType = scanner.nextLine();

		double basePremium = 0;
		double ageLoading = 0;
		double discount = 0;
		double totalPremium = 0;
		boolean eligible = true;

		if (age < 18) {
			System.out.println("Customer is not eligible");
			eligible = false;
		} else if (age > 60) {
			System.out.println("Manual underwriting required");
			eligible = false;
		}
		if (eligible) {
			if (coverageAmount == 500000) {
				basePremium = 8000;
			} else if (coverageAmount == 1000000) {
				basePremium = 12000;
			} else if (coverageAmount == 1500000) {
				basePremium = 16000;
			} else {
				System.out.println("Invalid coverage amount ");
				eligible = false;
			}
		}
		if (eligible) {
			if (age >= 46) {
				ageLoading = basePremium * 0.20;
			} else if (age >= 36) {
				ageLoading = basePremium * 0.10;
			}
		}
		if (eligible) {
			if (policyTerm == 2) {
				discount = (basePremium + ageLoading) * 0.05;
			} else if (policyTerm == 3) {
				discount = (basePremium + ageLoading) * 0.10;
			} else if (policyTerm != 1) {
				System.out.println("Invalid Policy Term");
				eligible = false;
			}
		}
		// step final calculate premium
		if (eligible) {
			totalPremium = basePremium + ageLoading - discount;
			// display final data
			System.out.println("\n====== Insurance Quotation =====");
			System.out.println("Customer Name\t: " + customerName);
			System.out.println("Customer Age\t: " + age);	
			System.out.println("Customer Email\t: " + customerEmail);
			System.out.println("Customer Mobile No.\t: " + customerMobile);
			System.out.println("Customer City\t: " + customerCity);
			System.out.println("Coverage\t: Rs. " + coverageAmount);
			System.out.println("Policy Term\t: " + policyTerm + " years");
			System.out.println("Policy Type\t: " + policyType);

			System.out.println("==================================");
			System.out.println("Base Premium\t: Rs. " + basePremium);
			System.out.println("Age Loading\t: Rs. " + ageLoading);
			System.out.println("Discount\t: Rs. " + discount);

			System.out.println("==================================");
			System.out.println("Final Premium\t: Rs. " + totalPremium);
			System.out.println("==================================");
			scanner.close();
		}
	}

}
