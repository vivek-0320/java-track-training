package executors.demo;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		BankAccount account = new BankAccount(10000.0);

		ExecutorService executorService = Executors.newFixedThreadPool(2);
		Future<String> f1 = executorService.submit(new CustomerTransaction(account, TransactionType.DEPOSIT, 5000.0));
		Future<String> f2 = executorService.submit(new CustomerTransaction(account, TransactionType.WITHDRAW, 3000.0));
		Future<String> f3 = executorService.submit(new CustomerTransaction(account, TransactionType.DEPOSIT, 2000.0));

		System.out.println(f1.get());
		System.out.println(f2.get());
		System.out.println(f3.get());

		executorService.shutdown();
		
		System.out.println("Final Balance: ");
		account.checkBalance();
	}
}
