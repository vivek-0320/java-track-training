package com.claim.service;

import java.util.concurrent.Callable;

import com.claim.model.InsurancePolicy;

public class ClaimSettlementTask implements Callable<Void> {

	InsurancePolicy policy;

	public ClaimSettlementTask(InsurancePolicy policy) {
		super();
		this.policy = policy;
	}

	@Override
	public Void call() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName() + " - Processing Claim");
		System.out.println(policy);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(Thread.currentThread().getName() + " - Claim Settled Successfully");
		return null;
	}

}
