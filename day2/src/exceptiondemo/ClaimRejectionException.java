package exceptiondemo;

public class ClaimRejectionException extends RuntimeException {
	public ClaimRejectionException(String message) {
		super(message);
	}
}
