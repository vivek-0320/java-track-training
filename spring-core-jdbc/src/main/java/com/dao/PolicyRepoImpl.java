package com.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.model.Policy;

//@Repository
public class PolicyRepoImpl implements PolicyRepo {

	private List<Policy> policies = new ArrayList<Policy>();

	@Override
	public void savePolicy(Policy policy) {
		policies.add(policy);
		System.out.println("Policy added succesfully");

	}

	@Override
	public Policy findById(int id) {
		return policies.stream().filter(p -> p.id() == id).findFirst().orElse(null);
	}

	@Override
	public List<Policy> findAll() {
		return policies;
	}

}
