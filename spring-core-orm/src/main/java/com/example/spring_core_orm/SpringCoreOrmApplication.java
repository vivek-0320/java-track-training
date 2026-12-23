package com.example.spring_core_orm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.spring_core_orm.model.Policy;
import com.example.spring_core_orm.service.PolicyService;

@SpringBootApplication
public class SpringCoreOrmApplication {

	public static void main(String[] args) {
		var ctx = SpringApplication.run(SpringCoreOrmApplication.class, args);
		var policyService = ctx.getBean(PolicyService.class);
		policyService.registerPolicy(new Policy(2, "John Green", "Vehicle", 15000.0));
		System.out.println("Policy registered successfully!");
//		Policy policy = policyService.getPolicyById(1);
//		System.out.println(policy);
//		var policies = policyService.getAllPolicies();
//		policies.forEach(System.out::println);
	}

}
