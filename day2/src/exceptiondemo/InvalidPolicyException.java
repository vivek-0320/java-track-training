package exceptiondemo;

public class InvalidPolicyException extends RuntimeException {
	public InvalidPolicyException(String message) {
		super(message);
	}
}
