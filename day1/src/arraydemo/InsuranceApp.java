package arraydemo;

import java.util.Scanner;

public class InsuranceApp {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		String branchName = "Pune";

		if (args.length > 0) {
			branchName = args[0];
		}

		System.out.println("================================");
		System.out.println("     " + Customer.companyName);
		System.out.println("     Branch: " + branchName);
		System.out.println("================================");

		System.out.println("\nEnter number of customers:");

		int customerCount = scanner.nextInt();

		if (customerCount < 1 || customerCount > 5) {

			System.out.println("Invalid customer count!");

			scanner.close();
			return;
		}

		Customer[] customers = new Customer[customerCount];
		for (int i = 0; i < customerCount; i++) {

			System.out.println("\n===== Register Customer " + (i + 1) + " =====");

			System.out.print("Customer ID: ");
			int id = scanner.nextInt();

			scanner.nextLine();

			System.out.print("Customer Name: ");
			String name = scanner.nextLine();

			System.out.print("Customer Age: ");
			int age = scanner.nextInt();

			scanner.nextLine();

			System.out.print("Customer City: ");
			String city = scanner.nextLine();

			customers[i] = new Customer(id, name, age, city);
		}

		InsurancePolicy[] policies = new InsurancePolicy[customerCount];
		System.out.println("\n===== POLICY REGISTRATION =====");

		for (int i = 0; i < customerCount; i++) {

			System.out.println("\n===== Register Policy " + (i + 1) + " =====");

			System.out.println("Customer: " + customers[i].getCustomerName());

			System.out.print("Policy Number: ");
			int policyNumber = scanner.nextInt();

			System.out.print("Coverage Amount (500000 / 1000000 / 1500000): ");
			int coverageAmount = scanner.nextInt();

			System.out.print("Policy Term (1 / 2 / 3 years): ");
			int policyTerm = scanner.nextInt();

			policies[i] = new InsurancePolicy(policyNumber, coverageAmount, policyTerm, customers[i]);
		}

		System.out.println("\n\n================================");
		System.out.println("       CUSTOMER DETAILS");
		System.out.println("================================");

		for (int i = 0; i < customerCount; i++) {
			System.out.println("\nCustomer " + (i + 1));
			customers[i].displayCustomerDetails(true);
		}

		System.out.println("\n\n================================");
		System.out.println("        POLICY DETAILS");
		System.out.println("================================");

		for (int i = 0; i < customerCount; i++) {
			System.out.println("\nPolicy " + (i + 1));
			policies[i].displayPolicyDetails();
		}

		System.out.println("\n================================");
		InsurancePolicy.displayTotalPolicies();
		System.out.println("================================");
		scanner.close();
	}
}