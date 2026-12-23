package main.com.insurance;

import java.util.List;

public interface InsuranceService {
	
	void addPolicy(InsurancePolicy policy);

	void cancelPolicy(int policyId);

	double calculatePremium(int policyId);

	InsurancePolicy getPolicy(int policyId);

	List<InsurancePolicy> getAllPolicies();

	int getPolicyCount();
}
