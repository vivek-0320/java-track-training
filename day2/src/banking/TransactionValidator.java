package banking;

@FunctionalInterface
public interface TransactionValidator {

	boolean validate(double amount);
}
