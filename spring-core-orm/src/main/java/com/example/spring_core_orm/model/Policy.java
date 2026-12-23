package com.example.spring_core_orm.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Policy {
	@Id
	private int policyId;
	private String customerName;
	private String policyType;
	private double policyAmount;
	public Policy(int policyId, String customerName, String policyType, double policyAmount) {
		super();
		this.policyId = policyId;
		this.customerName = customerName;
		this.policyType = policyType;
		this.policyAmount = policyAmount;
	}
	public Policy() {
		super();
	}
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
	public String getPolicyType() {
		return policyType;
	}
	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}
	public double getPolicyAmount() {
		return policyAmount;
	}
	public void setPolicyAmount(double policyAmount) {
		this.policyAmount = policyAmount;
	}
	
	
}
