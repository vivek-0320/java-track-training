
package exceptiondemo;

public abstract class InsurancePolicy {
	private String policyNumber;
	private double coverageAmount;
	private String status;
	private Customer customer;

	private static int totalPolicies = 0;

	public InsurancePolicy(String policyNumber, double coverageAmount, String status, Customer customer) {
		this.policyNumber = policyNumber;
		this.coverageAmount = coverageAmount;
		this.status = status;
		this.customer = customer;
		totalPolicies++;
	}
	
	public void validatePolicyNumber(String policyNumber) {
		 if(!(policyNumber != null && policyNumber.matches("INS-\\d{4}"))) {
			 throw new InvalidPolicyException("Policy number incorrect");
		 }
	}

	public abstract double calculatePremium();
	
	public String generateSummary() {
		return "Policy " + policyNumber 
				+ " | Customer: " + customer.getCustomerName()
				+ " | Coverage: " + coverageAmount 
				+ " | Status: " + status
				+ " | Premium: " + calculatePremium();
	}

	public static int getTotalPolicies() {
		return totalPolicies;
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public double getCoverageAmount() {
		return coverageAmount;
	}

	public void setCoverageAmount(double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

}
