package com.claim.main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

import com.claim.model.InsurancePolicy;
import com.claim.model.PolicyStatus;
import com.claim.service.ClaimSettlementTask;
import com.claim.service.PolicyService;

public class Main {

	public static void main(String[] args) throws Exception {

		List<InsurancePolicy> policies = List.of(
				new InsurancePolicy(1001, "Amit", "Health", 15000.0, 1000000.0, PolicyStatus.ACTIVE, "Mumbai"),
				new InsurancePolicy(1002, "Vivek", "Life", 20000.0, 2000000.0, PolicyStatus.EXPIRED, "Pune"),
				new InsurancePolicy(1003, "Rohit", "Auto", 10000.0, 500000.0, PolicyStatus.ACTIVE, "Delhi"),
				new InsurancePolicy(1004, "Priya", "Health", 12000.0, 800000.0, PolicyStatus.ACTIVE, "Bangalore"),
				new InsurancePolicy(1005, "Neha", "Life", 18000.0, 1500000.0, PolicyStatus.EXPIRED, "Chennai"),
				new InsurancePolicy(1006, "Rahul", "Auto", 9000.0, 400000.0, PolicyStatus.ACTIVE, "Pune"),
				new InsurancePolicy(1007, "Sanya", "Health", 16000.0, 1200000.0, PolicyStatus.ACTIVE, "Mumbai"),
				new InsurancePolicy(1008, "Karan", "Life", 22000.0, 2500000.0, PolicyStatus.EXPIRED, "Delhi"),
				new InsurancePolicy(1009, "Ananya", "Auto", 11000.0, 600000.0, PolicyStatus.ACTIVE, "Bangalore"),
				new InsurancePolicy(1010, "Aditya", "Health", 14000.0, 900000.0, PolicyStatus.ACTIVE, "Chennai"));
		Map<Integer, InsurancePolicy> policyMap = new HashMap<>();
		policies.forEach(policy -> policyMap.put(policy.getPolicyNumber(), policy));

		PolicyService policyService = new PolicyService(policies, policyMap);
		policyService.displayPolicies();

//		System.out.println("\n All Active Policies");
//		policies.stream().filter(f -> f.getPolicyStatus() == PolicyStatus.ACTIVE).forEach(System.out::println);
//
//		System.out.println("\n All Policies with Premium Amount greater than 20000");
//		policies.stream().filter(f -> f.getPremiumAmount() > 20000).forEach(System.out::println);
//
//		System.out.println("\n All Customers from Pune");
//		policies.stream().filter(f -> f.getCity().equalsIgnoreCase("pune")).forEach(System.out::println);
//
//		List<InsurancePolicy> sortedDescending = policies.stream()
//				.sorted((p1, p2) -> Double.compare(p2.getPremiumAmount(), p1.getPremiumAmount())).toList();
//		System.out.println("\n All Policies sorted by Premium Amount in Descending Order");
//		sortedDescending.forEach(System.out::println);
//
//		double totalPremiumCollection = policies.stream().map(f -> f.getPremiumAmount()).reduce(0.0, Double::sum);
//		System.out.println("\n Total Premium Collection: " + totalPremiumCollection);
//
//		double averageCoverageAmount = policies.stream().map(f -> f.getCoverageAmount()).reduce(0.0, Double::sum)
//				/ policies.size();
//		System.out.println("\n Average Coverage Amount: " + averageCoverageAmount);
//
//		int countOfActivePolicies = (int) policies.stream().filter(f -> f.getPolicyStatus() == PolicyStatus.ACTIVE)
//				.count();
//		System.out.println("\n Count of Active Policies: " + countOfActivePolicies);
//
//		InsurancePolicy highestCoveragePolicy = policies.stream()
//				.max((p1, p2) -> Double.compare(p1.getCoverageAmount(), p2.getCoverageAmount())).orElse(null);
//		System.out.println("\n Policy with Highest Coverage Amount: " + highestCoveragePolicy);
//
//		System.out.println("\n All Customers whose name starts with 'R'");
//		policies.stream().map(f -> f.getCustomerName()).filter(f -> f.startsWith("R")).forEach(System.out::println);
//
//		Map<String, List<InsurancePolicy>> policiesByType = policies.stream()
//				.collect(Collectors.groupingBy(InsurancePolicy::getPolicyType));
//		System.out.println("\n All Policies grouped by Policy Type");
//		policiesByType.forEach((type, policyList) -> {
//			System.out.println("Policy Type: " + type);
//			policyList.forEach(System.out::println);
//			System.out.println("---------------------------");
//		});

		ExecutorService executor = Executors.newFixedThreadPool(3);
		Future<Void> f1 = executor.submit(new ClaimSettlementTask(policies.get(0)));
		Future<Void> f2 = executor.submit(new ClaimSettlementTask(policies.get(2)));
		Future<Void> f3 = executor.submit(new ClaimSettlementTask(policies.get(4)));

		var r1 = f1.get();
		var r2 = f2.get();
		var r3 = f3.get();
		
		executor.shutdown();

		System.out.println("\n All Claim Settlements Completed Successfully");

	}
}
