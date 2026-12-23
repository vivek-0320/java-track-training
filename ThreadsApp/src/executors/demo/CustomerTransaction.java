package executors.demo;

import java.util.concurrent.Callable;

public class CustomerTransaction implements Callable<String> {
	private BankAccount account;
	private TransactionType transactionType;
	private double amount;

	public CustomerTransaction(BankAccount account, TransactionType transactionType, double amount) {
		this.account = account;
		this.transactionType = transactionType;
		this.amount = amount;
	}

	@Override
	public String call() {
		// TODO Auto-generated method stub
		try {
			switch (transactionType) {
			case DEPOSIT:
				account.deposit(amount);
				break;
			case WITHDRAW:
				account.withdraw(amount);
				break;
			case CHECK_BALANCE:
				account.checkBalance();
				break;
			default:
				System.out.println("Invalid transaction type");
			}
			return Thread.currentThread().getName() + " Transaction completed successfully";
		} catch (InsufficientFundsException e) {
			return Thread.currentThread().getName() + " " + e.getMessage();
		}
	}

}
