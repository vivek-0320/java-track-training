package bankingapp;

public class Main {
	public static void main(String[] args) {
		BankAccount account = new BankAccount(10000.0);

		Thread depositThread = new Thread(new CustomerTransaction(account, TransactionType.DEPOSIT, 5000.0),
				"DepositThread");
		Thread withdrawThread = new Thread(new CustomerTransaction(account, TransactionType.WITHDRAW, 3000.0),
				"WithdrawThread");

		depositThread.start();
		withdrawThread.start();

		try {
			depositThread.join();
			withdrawThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Final Balance: ");
		account.checkBalance();
	}
}
