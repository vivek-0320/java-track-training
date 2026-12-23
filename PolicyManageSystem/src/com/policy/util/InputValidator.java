package com.policy.util;

import com.policy.exception.PolicyNumberException;

public class InputValidator {

	public boolean isValidPolicyNumber(int policyNumber) throws PolicyNumberException {
		if (policyNumber < 0) {
			throw new PolicyNumberException("Error: Policy Number cannot be negative!");
		}
		return true;
	}
}
