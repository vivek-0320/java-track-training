package com.example.spring_core_orm.service;

import java.util.List;
import java.util.Optional;

import com.example.spring_core_orm.model.Policy;

public interface PolicyService {
	void registerPolicy(Policy policy);

	Optional<Policy> getPolicyById(int id);

	List<Policy> getAllPolicies();

}
