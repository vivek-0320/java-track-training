package com.claim.model;

import java.util.Objects;

public class InsurancePolicy {
	private int policyNumber;
	private String customerName;
	private String policyType;
	private double premiumAmount;
	private double coverageAmount;
	private PolicyStatus policyStatus;
	private String city;

	public InsurancePolicy(int policyNumber, String customerName, String policyType, double premiumAmount,
			double coverageAmount, PolicyStatus policyStatus, String city) {
		super();
		this.policyNumber = policyNumber;
		this.customerName = customerName;
		this.policyType = policyType;
		this.premiumAmount = premiumAmount;
		this.coverageAmount = coverageAmount;
		this.policyStatus = policyStatus;
		this.city = city;
	}

	public double getCoverageAmount() {
		return coverageAmount;
	}

	public void setCoverageAmount(double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}

	public int getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(int policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public double getPremiumAmount() {
		return premiumAmount;
	}

	public void setPremiumAmount(double premiumAmount) {
		this.premiumAmount = premiumAmount;
	}

	public PolicyStatus getPolicyStatus() {
		return policyStatus;
	}

	public void setPolicyStatus(PolicyStatus policyStatus) {
		this.policyStatus = policyStatus;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public int hashCode() {
		return Objects.hash(city, coverageAmount, customerName, policyNumber, policyStatus, policyType, premiumAmount);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		InsurancePolicy other = (InsurancePolicy) obj;
		return Objects.equals(city, other.city)
				&& Double.doubleToLongBits(coverageAmount) == Double.doubleToLongBits(other.coverageAmount)
				&& Objects.equals(customerName, other.customerName) && policyNumber == other.policyNumber
				&& policyStatus == other.policyStatus && Objects.equals(policyType, other.policyType)
				&& Double.doubleToLongBits(premiumAmount) == Double.doubleToLongBits(other.premiumAmount);
	}

	@Override
	public String toString() {
		return "InsurancePolicy [policyNumber=" + policyNumber + ", customerName=" + customerName + ", policyType="
				+ policyType + ", premiumAmount=" + premiumAmount + ", coverageAmount=" + coverageAmount
				+ ", policyStatus=" + policyStatus + ", city=" + city + "]";
	}

}
