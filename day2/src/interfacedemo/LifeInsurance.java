
package interfacedemo;

public class LifeInsurance extends InsurancePolicy implements Payable,Renewable,Claimable {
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

	@Override
	public void processclaim(double claimAmount) {
		if (claimAmount <= getCoverageAmount()) {
			System.out.println("Life insurance claim Approved...! ₹ " + claimAmount);
		} else {
			System.out.println("Claim exceed coverage amount...!");
		}

	}

	@Override
	public double calculateRenewPremium() {

		return calculatePremium() * 0.95;
	}

	@Override
	public void makePayment(double amount) {
		System.out.println("Life insurance premium payment recieved ₹ " + amount);

	}

}