package stringapp;

public class Main {
	public static void main(String[] args) {
		Customer c1 = new Customer(1, "John Doe", "New York");
		Customer c2 = new Customer(2, "Jane Smith", "Los Angeles");
		Customer c3 = new Customer(3, "Alice Johnson", "Los Angeles");
		
		InsurancePolicy[] policies = new InsurancePolicy[5];
		policies[0] = new InsurancePolicy("P001", 100000, "Active", c1);
		policies[1] = new InsurancePolicy("P002", 200000, "Expired", c2);
		policies[2] = new InsurancePolicy("P003", 150000, "Active", c3);
		policies[3] = new InsurancePolicy("P004", 250000, "Active", c1);
		
		PolicySearchService searchService = new PolicySearchService();
		System.out.println("Search by Customer Name (John):");
		searchService.searchPolicies(policies, "John", "customer");
		
		System.out.println("\nSearch by Status (Active):");
		searchService.searchPolicies(policies, "Active", "status");
		
		System.out.println("\nSearch by City (Los Angeles):");
		searchService.searchPolicies(policies, "Los Angeles", "city");
	}
}
