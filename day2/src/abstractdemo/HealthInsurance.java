package abstractdemo;

public class HealthInsurance extends InsurancePolicy {

	public HealthInsurance(String policyNumber, double coverageAmount, String status, Customer customer) {
		super(policyNumber, coverageAmount, status, customer);

	}

	@Override
	public double calculatePremium() {
		double premium = getCoverageAmount() * 0.035;
		if (getCustomer().getAge() > 45) {
			premium += premium * 0.20;
		}
		return premium;
	}

}