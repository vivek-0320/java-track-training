package staticdemo;

public class InsurancePolicy {
	private int policyNumber;
	private int coverageAmount;
	private int policyTerm;

	private Customer customer;

	public static int totalPolicies = 0;

	public InsurancePolicy(int policyNumber, int coverageAmount, int policyTerm, Customer customer) {
		super();
		this.policyNumber = policyNumber;
		this.coverageAmount = coverageAmount;
		this.policyTerm = policyTerm;
		this.customer = customer;

		totalPolicies++;
	}

	public double calculatePremium() {
		double basePremium = 0;
		double ageLoading = 0;
		double discount = 0;
		// determine base Premium
		if (coverageAmount == 500000) {
			basePremium = 8000;
		} else if (coverageAmount == 1000000) {
			basePremium = 12000;
		} else if (coverageAmount == 1500000) {
			basePremium = 16000;
		} else {
			return -1;
		}
		// Age based loading
		if (customer.getAge() >= 46) {
			ageLoading = basePremium * 0.20;
		} else if (customer.getAge() >= 36) {
			ageLoading = basePremium * 0.10;

		}

		if (policyTerm == 2) {
			discount = (basePremium + ageLoading) * 0.05;
		} else if (policyTerm == 3) {
			discount = (basePremium + ageLoading) * 0.10;
		} else if (policyTerm != 1) {
			return -1;
		}
		return basePremium + ageLoading - discount;

	}

	public void displayPolicyDetails() {

		System.out.println("Policy Number : " + policyNumber);
		System.out.println("Premium : " + calculatePremium());
		System.out.println("Coverage : Rs. " + coverageAmount);
		System.out.println("Policy Term : " + policyTerm + " years");
	}

	public static void displayTotalPolicies() {
		System.out.println("Total Policies Registered: " + totalPolicies);
	}
	
	@Override
	protected void finalize() throws Throwable {

		System.out.println("Finalization requested for policy: " + policyNumber);
	}
}
