package interfacedemo;

public class MainApp {

	public static void main(String[] args) {
		Customer c1 = new Customer(1, "John Doe", 25, "New York");
		Customer c2 = new Customer(2, "Jane Smith", 45, "Los Angeles");
		Customer c3 = new Customer(3, "Alice Johnson", 35, "Los Angeles");

		InsurancePolicy[] policies = new InsurancePolicy[5];
		policies[0] = new HealthInsurance("P001", 100000, "Active", c1);
		policies[1] = new HealthInsurance("P002", 200000, "Expired", c2);
		policies[2] = new LifeInsurance("P003", 150000, "Active", c3, 3);

		for (InsurancePolicy policy : policies) {
			if (policy != null) {
				System.out.println(policy.generateSummary());

				System.out.println("=============");
			}
		}

		System.out.println("Total Policies " + InsurancePolicy.getTotalPolicies());

		System.out.println("=============================");

		for (InsurancePolicy policy : policies) {
			if(policy == null) {
				continue;
			}
			System.out.println("\n Policy " + policy.getPolicyNumber());
			System.out.println("\n Premium " + policy.calculatePremium());
			if (policy instanceof Payable) {
				Payable payable = (Payable) policy;
				payable.makePayment(policy.calculatePremium());
			}
			if (policy instanceof Renewable) {
				Renewable payable = (Renewable) policy;
				payable.renewMessage();
				System.out.println("Renewal Premium " + payable.calculateRenewPremium());
			}
			if (policy instanceof Claimable) {
				Claimable payable = (Claimable) policy;
				payable.processclaim(1000000);

			}
		}

	}

}
