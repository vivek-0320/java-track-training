package com.day1;

public class InsurancePolicy {

	private int policyNumber;
	private int coverageAmount;
	private int policyTerm;

	private Customer customer;

	public InsurancePolicy(int policyNumber, int coverageAmount, int policyTerm, Customer customer) {
		this.policyNumber = policyNumber;
		this.coverageAmount = coverageAmount;
		this.policyTerm = policyTerm;
		this.customer = customer;
	}

	public double calculatePremium() {
		double basePremium = 0;
		double ageLoading = 0;
		double discount = 0;

		if (coverageAmount == 500000) {
			basePremium = 8000;
		} else if (coverageAmount == 1000000) {
			basePremium = 12000;
		} else if (coverageAmount == 1500000) {
			basePremium = 16000;
		} else {
			return -1;
		}

		if (customer.getAge() >= 46) {
			ageLoading = basePremium * 0.20;
		} else if (customer.getAge() >= 36) {
			ageLoading = basePremium * 0.10;
		}

		if (policyTerm == 2) {
			discount = (basePremium + ageLoading) * 0.05;
		} else if (policyTerm == 3) {
			discount = (basePremium + ageLoading) * 0.10;
		} else if (policyTerm != 1) {
			return -1;
		}

		return basePremium + ageLoading - discount;
	}

	public void displayInfo() {
		System.out.println("Policy Number\t: " + policyNumber);
		System.out.println("Coverage\t: Rs. " + coverageAmount);
		System.out.println("Policy Term\t: " + policyTerm + " years");
		System.out.println("Final Premium\t: Rs. " + calculatePremium());
	}

}
