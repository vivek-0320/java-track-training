
package abstractdemo;

public class LifeInsurance extends InsurancePolicy {
	private int policyTerm;

	public LifeInsurance(String policyNumber, double coverageAmount, String status, Customer customer, int policyTerm) {
		super(policyNumber, coverageAmount, status, customer);
		this.policyTerm = policyTerm;

	}

	@Override
	public double calculatePremium() {
		double premium = getCoverageAmount() * 0.008 * policyTerm;
		if (policyTerm >= 3) {
			premium -= premium * 0.10;
		}
		return premium;
	}

}