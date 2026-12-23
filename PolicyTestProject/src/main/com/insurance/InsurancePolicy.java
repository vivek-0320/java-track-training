package main.com.insurance;

public class InsurancePolicy {
	
	private int policyId;
	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getSumInsured() {
		return sumInsured;
	}

	public void setSumInsured(double sumInsured) {
		this.sumInsured = sumInsured;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	private String customerName;
	private int age;
	private double sumInsured;
	private boolean active;
	
	public InsurancePolicy(int policyId, String customerName, int age, double sumInsured, boolean active) {
		super();
		this.policyId = policyId;
		this.customerName = customerName;
		this.age = age;
		this.sumInsured = sumInsured;
		this.active = active;
	}

}
