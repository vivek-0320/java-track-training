package com.service;

import java.util.List;

import com.model.Policy;

public interface PolicyService {
	void registerPolicy(Policy policy);
	Policy getPolicyById(int id);
	List<Policy> getAllPolicies();

}
