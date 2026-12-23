package com.example.spring_rest.controller;

import com.example.spring_rest.entity.Policy;
import com.example.spring_rest.service.PolicyService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

@RestController
@Validated
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping("/register-policy")
    public String registerPolicy(@Valid @RequestBody Policy policy) {
        policyService.addPolicy(policy);
        return "Policy registered";
    }

    @GetMapping("/policy/{id}")
    public String getPolicy(@PathVariable @Positive(message = "Policy ID must be greater than zero") int id) {
        return policyService.getPolicy(id).toString();
    }

    @GetMapping("/policies")
    public String getAllPolicies() {
        return policyService.getAllPolicies().toString();
    }
}
