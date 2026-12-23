package interfacedemo;

public class MotorInsurance extends InsurancePolicy implements Payable, Renewable, Claimable {
	private String vehicleType;

	public MotorInsurance(String policyNumber, double coverageAmount, String status, Customer customer,
			String vehicleType) {
		super(policyNumber, coverageAmount, status, customer);
		this.vehicleType = vehicleType;
	}

	@Override
	public double calculatePremium() {
		double premium = getCoverageAmount() * 0.02;
		if (vehicleType.equalsIgnoreCase("SUV")) {
			premium += premium * 0.15;
		}
		return premium;
	}

	@Override
	public void processclaim(double claimAmount) {
		if (claimAmount <= getCoverageAmount()) {
			System.out.println("Motor insurance claim Approved...! ₹ " + claimAmount);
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
		System.out.println("Motor insurance premium payment recieved ₹ " + amount);

	}

}
