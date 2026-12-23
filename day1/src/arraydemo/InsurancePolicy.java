package arraydemo;

public class InsurancePolicy {

	private int policyNumber;
	private int coverageAmount;
	private int policyTerm;

	private Customer customer;

	public static int totalPolicies = 0;

	public InsurancePolicy(int policyNumber, int coverageAmount, int policyTerm, Customer customer) {

		this.policyNumber = policyNumber;
		this.coverageAmount = coverageAmount;
		this.policyTerm = policyTerm;
		this.customer = customer;

		totalPolicies++;
	}

	public double getBasePremium() {

		double premium;

		if (coverageAmount == 500000) {
			premium = 8000;
		} else if (coverageAmount == 1000000) {
			premium = 12000;
		} else if (coverageAmount == 1500000) {
			premium = 16000;
		} else {
			return -1;
		}

		return premium;
	}

	public double calculateAgeLoading(double basePremium) {

		double loading = 0;

		if (customer.getAge() >= 46) {
			loading = basePremium * 0.20;
		} else if (customer.getAge() >= 36) {
			loading = basePremium * 0.10;
		}

		return loading;
	}

	public double calculatePremium() {

		return calculatePremium(true);
	}

	public double calculatePremium(boolean applyDiscount) {

		double basePremium = getBasePremium();

		if (basePremium < 0) {
			return -1;
		}

		if (policyTerm < 1 || policyTerm > 3) {
			return -1;
		}

		double loading = calculateAgeLoading(basePremium);

		double subTotal = basePremium + loading;

		double discount = 0;

		if (applyDiscount) {

			if (policyTerm == 2) {
				discount = subTotal * 0.05;
			} else if (policyTerm == 3) {
				discount = subTotal * 0.10;
			}
		}

		return subTotal - discount;
	}

	public void displayPolicyDetails() {

		System.out.println("Policy Number   : " + policyNumber);

		System.out.println("Coverage Amount : Rs. " + coverageAmount);

		System.out.println("Policy Term     : " + policyTerm + " years");

		double premium = calculatePremium();

		if (premium == -1) {
			System.out.println("Invalid policy details!");
		} else {
			System.out.println("Premium         : Rs. " + premium);
		}

		System.out.println("Customer Name   : " + customer.getCustomerName());

		System.out.println("Customer ID     : " + customer.getCustomerId());
	}

	public static void displayTotalPolicies() {

		System.out.println("Total Policies Registered: " + totalPolicies);
	}
}