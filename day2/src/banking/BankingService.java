package banking;

public interface BankingService {

	public void deposit(double amount) throws InvalidAmountException;
	public void withdraw(double amount) throws InvalidAmountException, InsufficientsFundException;
	public double checkBalance();
	public default void openFDAccount()
	{
		System.out.println("Optional for customers");
	}
}
