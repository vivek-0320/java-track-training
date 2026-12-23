package banking;

public class BankAccount implements BankingService {

	private String accountHolder;
	private double balance;
	TransactionValidator validator;
	
	BankAccount(String accountHolder, double balance, TransactionValidator validator) {
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.validator = validator;
	}

	@Override
	public void deposit(double amount) throws InvalidAmountException {
		if(!validator.validate(amount)) {
			throw new InvalidAmountException("Inavlid amount for deposit");
		}
		balance += amount;
		System.out.println("Deposit successful: "+amount);
	}

	@Override
	public void withdraw(double amount) throws InvalidAmountException, InsufficientsFundException {
		if(!validator.validate(amount)) {
			throw new InvalidAmountException("Inavlid amount for withdraw");
		}
		if(balance < amount) {
			throw new InsufficientsFundException("Insufficient fund for withdraw");
		}
		balance -= amount;
		System.out.println("Withdraw successful: "+amount);
	}

	@Override
	public double checkBalance() {
		return balance;
	}
	
}
