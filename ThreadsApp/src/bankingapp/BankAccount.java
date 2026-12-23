package bankingapp;

public class BankAccount implements TransactionService {
	private double balance;

	public BankAccount(double balance) {
		this.balance = balance;
	}

	@Override
	public synchronized void deposit(double amount) {
		balance += amount;
		System.out.println(Thread.currentThread().getName() + " - Deposited: " + amount);
	}

	@Override
	public synchronized void withdraw(double amount) throws InsufficientFundsException {
		if (amount > balance) {
			throw new InsufficientFundsException("Insufficient funds for withdrawal: " + amount);
		}
		balance -= amount;
		System.out.println(Thread.currentThread().getName() + " - Withdraw: " + amount);

	}

	@Override
	public synchronized void checkBalance() {
		System.out.println(Thread.currentThread().getName() + " - Balane: " + balance);
	}

}
