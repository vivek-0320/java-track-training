package com.example.spring_rest.service;

import com.example.spring_rest.dao.PolicyDao;
import com.example.spring_rest.entity.Policy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService{

    @Autowired
    private PolicyDao policyDao;


    @Override
    public Policy addPolicy(Policy policy) {
        return policyDao.addPolicy(policy);
    }

    @Override
    public Policy getPolicy(int id) {
        return policyDao.getPolicy(id);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policyDao.getAllPolicies();
    }
}
