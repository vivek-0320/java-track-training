package com.policy.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNumberException;
import com.policy.model.HealthInsurance;
import com.policy.model.InsurancePolicy;
import com.policy.model.LifeInsurance;
import com.policy.model.PolicyDetails;
import com.policy.model.PolicyStatus;
import com.policy.util.InputValidator;

public class InsuranceServiceImpl implements InsuranceService {

	Map<Integer, InsurancePolicy> policies = new HashMap<>();
	InputValidator validator;

	public InsuranceServiceImpl(InputValidator validator) {
		this.validator = validator;
	}

	@Override
	public void addInsurancePolicy(int policyNumber, String customerName, String insuranceCompany, String policyType,
			double premiumAmount, PolicyStatus status) throws PolicyNumberException, DuplicatePolicyException {
		validator.isValidPolicyNumber(policyNumber);
		if (policies.containsKey(policyNumber)) {
			throw new DuplicatePolicyException("Error: Policy Number already exists!");
		}
		var details = new PolicyDetails(policyNumber, customerName, insuranceCompany, policyType,
				premiumAmount, status);
		var newPolicy = policyType.equalsIgnoreCase("health") ? new HealthInsurance(details)
				: new LifeInsurance(details);
		policies.put(policyNumber, newPolicy);
	}

	@Override
	public Optional<InsurancePolicy> searchPolicyByNumber(int policyNumber) throws PolicyNumberException {
		validator.isValidPolicyNumber(policyNumber);
		return Optional.ofNullable(policies.get(policyNumber));
	}

	@Override
	public void displayAllPolicies() {
		System.out.println("All Insurance Policies:");
		policies.values().forEach(policy -> {
			displayPolicyDetails(policy);
		});
	}

	@Override
	public void displayHealthInsurancePolicies() {
		policies.values().stream().filter(policy -> policy instanceof HealthInsurance).forEach(policy -> {
			displayPolicyDetails(policy);
		});
	}

	@Override
	public void displayLifeInsurancePolicies() {
		policies.values().stream().filter(policy -> policy instanceof LifeInsurance).forEach(policy -> {
			displayPolicyDetails(policy);
		});
	}

	@Override
	public void displayPolicyDetails(InsurancePolicy policy) {
		var details = policy.getPolicyDetails();
		System.out.println(POLICY_DETAILS_FORMAT.formatted(details.policyNumber(),
				details.customerName(), details.insuranceCompany(),
				details.policyType(), details.premiumAmount(),
				details.status()));

	}

	private final String POLICY_DETAILS_FORMAT = """
			Policy Number: %d
			Customer Name: %s
			Insurance Company: %s
			Policy Type: %s
			Premium Amount: %.2f
			Status: %s
			---------------------------
			""";

}