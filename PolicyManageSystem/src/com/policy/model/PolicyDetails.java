package com.policy.model;

public record PolicyDetails(
		int policyNumber,
		String customerName,
		String insuranceCompany,
		String policyType,
		double premiumAmount,
		PolicyStatus status
		) {

}
