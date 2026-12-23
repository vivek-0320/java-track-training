package com.example.spring_core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.PolicyConfig;
import com.model.Policy;
import com.service.PolicyService;

public class SpringCoreApplication {

	public static void main(String[] args) {
		// load spring container
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(PolicyConfig.class);

		PolicyService service = ctx.getBean(PolicyService.class);

		service.registerPolicy(new Policy(101, "ABCD", 10000));

		service.getAllPolicies().forEach(System.out::println);

	}

}
