package com.example.spring_rest.dao;

import com.example.spring_rest.entity.Policy;
import com.example.spring_rest.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PolicyDaoImpl implements PolicyDao{

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Policy addPolicy(Policy policy) {
        if(policyRepository.existsById(policy.getId()))
            return null;
        Policy saved = policyRepository.save(policy);
        System.out.println("Policy added : "+policy.getId());
        return saved;
    }

    @Override
    public Policy getPolicy(int id) {
        return policyRepository.getById(id).orElse(null);
    }

    @Override
    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }
}
