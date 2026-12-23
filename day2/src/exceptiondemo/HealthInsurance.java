package exceptiondemo;

public class HealthInsurance extends InsurancePolicy implements Payable, Renewable, Claimable {

	public HealthInsurance(String policyNumber, double coverageAmount, String status, Customer customer) {
		super(policyNumber, coverageAmount, status, customer);

	}

	@Override
	public double calculatePremium() {
		// TODO Auto-generated method stub
		double premium = getCoverageAmount() * 0.035;
		if (getCustomer().getAge() > 45) {
			premium += premium * 0.20;
		}
		return premium;
	}

	@Override
	public void processclaim(double claimAmount) {
		if (claimAmount <= getCoverageAmount()) {
			System.out.println("Health claim Approved...! ₹ " + claimAmount);
		} else {
			throw new InsufficientCoverageException("Claim amount exceeded coverage limit");
		}

	}

	@Override
	public double calculateRenewPremium() {

		return calculatePremium() * 0.95;
	}

	@Override
	public void makePayment(double amount) {
		if(amount > calculatePremium()*0.1) {
			throw new InvalidPaymentException("Payment should not exceed the premium by 10%");
		}
			
		System.out.println("Health premium payment recieved ₹ " + amount);

	}

}