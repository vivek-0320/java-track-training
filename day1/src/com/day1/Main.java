package com.day1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("===== Insurance Registration======");

		System.out.println("Enter Customer ID ");
		int customerId = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter Customer Name ");
		String customerName = scanner.nextLine();
		System.out.println("Enter Customer Age ");
		int age = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter Customer City ");
		String city = scanner.nextLine();
		System.out.println("Enter Customer Email ");
		String email = scanner.nextLine();
		System.out.println("Enter Customer Mobile No. ");
		String mobileNo = scanner.nextLine();
		System.out.println("Enter Customer Gender ");
		String gender = scanner.nextLine();

		Customer customer = new Customer(customerId, customerName, age, city, email, mobileNo, gender);

		System.out.println("Enter Policy Number ");
		int policyNumber = scanner.nextInt();
		System.out.println("Enter Coverage Amount (500000 /1000000/ 1500000) : ");
		int coverageAmount = scanner.nextInt();
		System.out.println("Enter Policy term (1 /2/ 3 Years) : ");
		int policyTerm = scanner.nextInt();
		InsurancePolicy insurancePolicy1 = new InsurancePolicy(policyNumber, coverageAmount, policyTerm, customer);

		System.out.println("Enter Policy Number ");
		policyNumber = scanner.nextInt();
		System.out.println("Enter Coverage Amount (500000 /1000000/ 1500000) : ");
		coverageAmount = scanner.nextInt();
		System.out.println("Enter Policy term (1 /2/ 3 Years) : ");
		policyTerm = scanner.nextInt();
		InsurancePolicy insurancePolicy2 = new InsurancePolicy(policyNumber, coverageAmount, policyTerm, customer);

		if (age < 18) {
			System.out.println("Customer is not eligible");
		} else if (age > 60) {
			System.out.println("Manual underwriting required");
		} else if (insurancePolicy1.calculatePremium() < 0 && insurancePolicy2.calculatePremium() < 0) {
			System.out.println("Invalid Policy Details");
		} else {
			System.out.println("\n======Insurance Quotation=====");
			customer.displayInfo();
			System.out.println("======= Policy 1 ===========");
			insurancePolicy1.displayInfo();
			System.out.println("============================");
			System.out.println("======= Policy 2 ===========");
			insurancePolicy2.displayInfo();
			System.out.println("============================");
		}
		scanner.close();
	}
}
