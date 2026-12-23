package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.PolicyRepo;
import com.model.Policy;

@Service
public class PolicyServiceImpl implements PolicyService {

	@Autowired
	private PolicyRepo policyRepo;

	@Override
	public void registerPolicy(Policy policy) {
		policyRepo.savePolicy(policy);

	}

	@Override
	public Policy getPolicyById(int id) {
		return policyRepo.findById(id);
	}

	@Override
	public List<Policy> getAllPolicies() {
		return policyRepo.findAll();
	}

}
