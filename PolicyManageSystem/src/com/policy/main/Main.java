package com.policy.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNotFoundException;
import com.policy.exception.PolicyNumberException;
import com.policy.model.PolicyStatus;
import com.policy.service.InsuranceServiceImpl;
import com.policy.util.InputValidator;

public class Main {

	static {
		System.out.println("Welcome to the Insurance Policy Management System!");
	}

	public static void addInsurancePolicy(InsuranceServiceImpl insuranceService, Scanner scanner, String policyType) {
		try {
			System.out.print("Enter Policy Number: ");
			var policyNumber = scanner.nextInt();
			scanner.nextLine();
			System.out.print("Enter Customer Name: ");
			var customerName = scanner.nextLine();
			System.out.print("Enter Insurance Company: ");
			var insuranceCompany = scanner.nextLine();
			System.out.print("Enter Premium Amount: ");
			var premiumAmount = scanner.nextDouble();
			System.out.print("Enter Policy Status (ACTIVE, PENDING, EXPIRED): ");
			var statusInput = scanner.next().toUpperCase();
			var status = PolicyStatus.valueOf(statusInput);

			insuranceService.addInsurancePolicy(policyNumber, customerName, insuranceCompany, policyType, premiumAmount,
					status);
			System.out.println(policyType + " Insurance Policy added successfully!");
		} catch (InputMismatchException e) {
			scanner.nextLine();
			System.err.println("Error: Invalid input! Please enter a valid policy number.");
		} catch (IllegalArgumentException e) {
			System.err.println("Error: Invalid policy status! Please enter ACTIVE, PENDING, or EXPIRED.");
		} catch (PolicyNumberException | DuplicatePolicyException e) {
			System.err.println(e.getMessage());
		}
	}

	public static void searchPolicy(InsuranceServiceImpl insuranceService, Scanner scanner) {
		try {
			System.out.print("Enter Policy Number to search: ");
			var policyNumber = scanner.nextInt();
			var policy = insuranceService.searchPolicyByNumber(policyNumber)
					.orElseThrow(() -> new PolicyNotFoundException("Error: Policy not found!"));
			System.out.println("Policy Found:");
			insuranceService.displayPolicyDetails(policy);
		} catch (InputMismatchException e) {
			scanner.nextLine();
			System.err.println("Error: Invalid input! Please enter a valid policy number.");
		} catch (PolicyNumberException | PolicyNotFoundException e) {
			System.err.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		var validator = new InputValidator();
		var insuranceService = new InsuranceServiceImpl(validator);
		var scanner = new Scanner(System.in);
		try {
			insuranceService.addInsurancePolicy(1001, "Amit", "Chubb", "Health", 5000.0, PolicyStatus.ACTIVE);
			insuranceService.addInsurancePolicy(2001, "Jai", "Canara HSBC", "Life", 10000.0, PolicyStatus.ACTIVE);
			insuranceService.addInsurancePolicy(1002, "Shreya", "Muthoot", "Health", 6000.0, PolicyStatus.PENDING);

			var choice = 0;
			do {
				System.out.println("\nMenu:");
				System.out.println("""
						1. Add Health Insurance
						2. Add Life Insurance
						3. Search Policy
						4. Display All Policies
						5. Display Health Policies
						6. Display Life Policies
						7. Exit
						""");
				try {
					choice = scanner.nextInt();
				} catch (InputMismatchException e) {
					scanner.nextLine();
					System.err.println("Invalid input! Please enter a number between 1 and 7.");
					continue;
				}
				switch (choice) {
				case 1:
					addInsurancePolicy(insuranceService, scanner, "Health");
					break;
				case 2:
					addInsurancePolicy(insuranceService, scanner, "Life");
					break;
				case 3:
					searchPolicy(insuranceService, scanner);
					break;
				case 4:
					insuranceService.displayAllPolicies();
					break;
				case 5:
					insuranceService.displayHealthInsurancePolicies();
					break;
				case 6:
					insuranceService.displayLifeInsurancePolicies();
					break;
				case 7:
					System.out.println("Exiting the application...");
					break;
				default:
					System.out.println("Invalid choice! Please try again.");
				}
			} while (choice != 7);

		} catch (Exception e) {
			System.err.println(e.getMessage());
		} finally {
			scanner.close();
			System.out.println("Thank you for using the Insurance Policy Management System!");
		}

	}

}
