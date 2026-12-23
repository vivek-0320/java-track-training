package stringapp;

public class PolicySearchService {
	public void searchPolicies(InsurancePolicy[] policies, String searchText, String searchType) {
		String keyword = searchText.strip();

		switch (searchType.toLowerCase()) {
		case "customer" -> {
			for (InsurancePolicy policy : policies) {
				if (policy != null
						&& policy.getCustomer().getCustomerName().toLowerCase().contains(keyword.toLowerCase())) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		case "status" -> {
			for (InsurancePolicy policy : policies) {
				if (policy != null && policy.getStatus().equalsIgnoreCase(keyword)) {
					System.out.println(policy.generateSummary());
				}
			}
		}

		case "city" -> {
			for (InsurancePolicy policy : policies) {
				if (policy != null && policy.getCustomer().getCity().equalsIgnoreCase(keyword)) {
					System.out.println(policy.generateSummary());
				}
			}
		}
		default -> System.out.println("Invalid search type");
		}
	}

	public void searchCustomersByNamePrefix(Customer[] customers, String prefix) {
		String keyword = prefix.strip();
		for (Customer customer : customers) {
			if (customer != null && customer.getCustomerName().toLowerCase().startsWith(keyword.toLowerCase())) {
				System.out.println("Customer ID: " + customer.getCustomerId() + ", Name: " + customer.getCustomerName()
						+ ", City: " + customer.getCity());
			}
		}
	}

	public String extractNumericFromPolicyNumber(String policyNumber) {
		if (policyNumber != null && policyNumber.length() > 4) {
			return policyNumber.substring(4); // Assuming the format is INS-XXXX
		}
		return "";
	}

	public boolean validatePolicyNumber(String policyNumber) {
		return policyNumber != null && policyNumber.matches("INS-\\d{4}");
	}

	public void searchPoliciesByStatus(InsurancePolicy[] policies) {
		for (InsurancePolicy policy : policies) {
			if (policy != null && (policy.getStatus().equalsIgnoreCase("Active")
					|| policy.getStatus().equalsIgnoreCase("Pending"))) {
				System.out.println(policy.generateSummary());
			}
		}
	}

	public void processCommaSeparatedCustomerNames(String customerNames) {
		if (customerNames != null && !customerNames.isEmpty()) {
			String[] namesArray = customerNames.split(",");
			for (String name : namesArray) {
				System.out.println("Customer Name: " + name.strip());
			}
		}
	}
}
