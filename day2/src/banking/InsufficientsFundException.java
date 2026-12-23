package banking;

public class InsufficientsFundException extends Exception {

	InsufficientsFundException(String message) {
		super(message);
	}
}
