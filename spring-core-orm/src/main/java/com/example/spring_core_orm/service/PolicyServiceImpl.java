package com.example.spring_core_orm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_core_orm.dao.PolicyRepoApp;
import com.example.spring_core_orm.model.Policy;

@Service
public class PolicyServiceImpl implements PolicyService {

	@Autowired
	private PolicyRepoApp policyRepo;

	@Override
	public void registerPolicy(Policy policy) {
		policyRepo.save(policy);

	}

	@Override
	public Optional<Policy> getPolicyById(int id) {
		return policyRepo.findById(id);
	}

	@Override
	public List<Policy> getAllPolicies() {
		return policyRepo.findAll();
	}

}
