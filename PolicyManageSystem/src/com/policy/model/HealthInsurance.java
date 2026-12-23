package com.policy.model;


public record HealthInsurance(PolicyDetails getPolicyDetails) implements InsurancePolicy {

	@Override
	public String policyCategory() {
		return "Health Insurance";
	}


}
