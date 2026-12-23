package bankingapp;

public class CustomerTransaction implements Runnable {
	private BankAccount account;
	private TransactionType transactionType;	
	private double amount;
	
	public CustomerTransaction(BankAccount account, TransactionType transactionType, double amount) {
		this.account = account;
		this.transactionType = transactionType;
		this.amount = amount;
	}

	@Override
	public void run() {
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
		} catch (InsufficientFundsException e) {
			System.out.println(Thread.currentThread().getName() + " - Insufficient funds for withdrawal: " + amount);
		}
	}
	
	
}
