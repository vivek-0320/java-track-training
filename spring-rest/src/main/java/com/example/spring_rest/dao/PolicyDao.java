package com.example.spring_rest.dao;

import com.example.spring_rest.entity.Policy;

import java.util.List;

public interface PolicyDao {

    Policy addPolicy(Policy policy);

    Policy getPolicy(int id);

    List<Policy> getAllPolicies();
}
