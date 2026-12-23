package com.claim.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.claim.model.InsurancePolicy;

public class PolicyService {
	private List<InsurancePolicy> policies;
	private Map<Integer, InsurancePolicy> policyMap;

	public PolicyService(List<InsurancePolicy> policies, Map<Integer, InsurancePolicy> policyMap) {
		super();
		this.policies = policies;
		this.policyMap = policyMap;
	}

	public void addPolicy(InsurancePolicy policy) {
		policies.add(policy);
		policyMap.put(policy.getPolicyNumber(), policy);
	}

	public List<InsurancePolicy> getPolicies() {
		return policies;
	}

	public void displayPolicies() {
		System.out.println("============== Insurance Policies ===============");
		System.out.printf("%-15s | %-15s | %-15s | %-15s | %-15s | %-10s | %-10s%n", "Policy Number", "Customer Name",
				"Policy Type", "Premium Amount", "Coverage Amount", "Status", "City");
		System.out.println("---------------------------------------------------------------"
				+ "---------------------------------------------------");
		for (InsurancePolicy policy : policies) {
			System.out.printf("%-15d | %-15s | %-15s | %-15.2f | %-15.2f | %-10s | %-10s%n", policy.getPolicyNumber(),
					policy.getCustomerName(), policy.getPolicyType(), policy.getPremiumAmount(),
					policy.getCoverageAmount(), policy.getPolicyStatus(), policy.getCity());
		}
		System.out.println("---------------------------------------------------------------"
				+ "---------------------------------------------------");
	}

	public Optional<InsurancePolicy> getPolicyByNumber(int policyNumber) {
		return Optional.ofNullable(policyMap.get(policyNumber));
	}

}
