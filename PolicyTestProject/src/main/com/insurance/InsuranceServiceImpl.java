package main.com.insurance;

import java.util.ArrayList;
import java.util.List;

public class InsuranceServiceImpl implements InsuranceService {

	private List<InsurancePolicy> policies = new ArrayList<>();

	@Override
	public void addPolicy(InsurancePolicy policy) {

		if (policy == null) {
			throw new IllegalArgumentException("Policy cannot be null");
		}

		if (policy.getAge() < 18 || policy.getAge() > 100) {
			throw new IllegalArgumentException("Invalid customer age");
		}

		boolean exists = policies.stream().anyMatch(p -> p.getPolicyId() == policy.getPolicyId());

		if (exists) {
			throw new IllegalArgumentException("Duplicate policy ID");
		}

		policies.add(policy);
	}

	@Override
	public void cancelPolicy(int policyId) {

		InsurancePolicy policy = getPolicy(policyId);

		if (policy == null) {
			throw new IllegalArgumentException("Policy not found");
		}

		policy.setActive(false);
	}

	@Override
	public double calculatePremium(int policyId) {

		InsurancePolicy policy = getPolicy(policyId);

		if (policy == null) {
			throw new IllegalArgumentException("Policy not found");
		}

		if (!policy.isActive()) {
			throw new IllegalStateException("Cancelled policy cannot be calculated");
		}

		double premium = 5000;

		if (policy.getAge() < 25) {
			premium -= 500;
		}

		if (policy.getAge() > 45) {
			premium += 1000;
		}

		if (policy.getSumInsured() > 1000000) {
			premium += 750;
		}

		return premium;
	}

	@Override
	public InsurancePolicy getPolicy(int policyId) {

		return policies.stream().filter(p -> p.getPolicyId() == policyId).findFirst().orElse(null);
	}

	@Override
	public List<InsurancePolicy> getAllPolicies() {
		return new ArrayList<>(policies);
	}

	@Override
	public int getPolicyCount() {
		return policies.size();
	}
}
