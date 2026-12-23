package com.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.model.Policy;

public interface PolicyRepo {

	void savePolicy(Policy policy);

	Policy findById(int id);

	List<Policy> findAll();

}
