package com.example.spring_core_jdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.PolicyConfig;
import com.model.Policy;
import com.service.PolicyService;

@SpringBootApplication(scanBasePackages = "com")
public class SpringCoreJdbcApplication {

	public static void main(String[] args) {
		var ctx = SpringApplication.run(SpringCoreJdbcApplication.class, args);
		var policyService = ctx.getBean(PolicyService.class);
		policyService.registerPolicy(new Policy(2, "John Green", "Vehicle", 15000.0));
//		Policy policy = policyService.getPolicyById(1);
//		System.out.println(policy);
//		var policies = policyService.getAllPolicies();
//		policies.forEach(System.out::println);
	}

}
