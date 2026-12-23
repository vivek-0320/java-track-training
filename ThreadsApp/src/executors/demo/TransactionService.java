package executors.demo;

public interface TransactionService {
	void deposit(double amount);

	void withdraw(double amount) throws InsufficientFundsException;

	void checkBalance();
}
