package com.example.spring_rest.service;

import com.example.spring_rest.entity.Policy;

import java.util.List;

public interface PolicyService {
    Policy addPolicy(Policy policy);
    Policy getPolicy(int id);
    List<Policy> getAllPolicies();

}
