package exceptiondemo;

public class Main {

	public static void main(String[] args) {

		try {
			Customer customer = new Customer(101, "John Doe", 30, "New York");
			HealthInsurance healthInsurance = new HealthInsurance("INS-1234", 100000, "Active", customer);
			healthInsurance.makePayment(4000);
		} catch (InvalidCustomerAgeException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (InvalidPolicyException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (InvalidPaymentException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (InsufficientCoverageException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			System.out.println("Payment attempt completed.");
		}
	}
}
