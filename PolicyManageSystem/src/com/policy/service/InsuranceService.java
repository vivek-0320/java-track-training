package com.policy.service;

import java.util.Optional;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNumberException;
import com.policy.model.InsurancePolicy;
import com.policy.model.PolicyStatus;

public interface InsuranceService {

	void addInsurancePolicy(int policyNumber, String customerName, String insuranceCompany, String policyType,
			double premiumAmount, PolicyStatus status) throws PolicyNumberException, DuplicatePolicyException;

	Optional<InsurancePolicy> searchPolicyByNumber(int policyNumber) throws PolicyNumberException;

	void displayPolicyDetails(InsurancePolicy policy);

	void displayAllPolicies();

	void displayHealthInsurancePolicies();

	void displayLifeInsurancePolicies();

}
