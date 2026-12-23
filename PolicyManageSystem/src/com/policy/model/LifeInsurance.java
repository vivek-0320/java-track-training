package com.policy.model;

public record LifeInsurance(PolicyDetails getPolicyDetails) implements InsurancePolicy {

	@Override
	public String policyCategory() {
		return "Life Insurance";
	}


}
