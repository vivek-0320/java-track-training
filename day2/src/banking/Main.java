package banking;

public class Main {

	public static void main(String[] args) {
		TransactionValidator validator = amount -> amount > 0;
		BankingService service = new BankAccount("Vivek", 5000, validator);
		try {
			service.deposit(5000);
			service.withdraw(6000);
			System.out.println(service.checkBalance());
			service.withdraw(10000);
		} catch (InvalidAmountException | InsufficientsFundException e) {
			System.err.println("Error: " + e.getMessage());
		}
	}
}
