package exceptiondemo;

public class InvalidCustomerAgeException extends RuntimeException { 
	public InvalidCustomerAgeException(String message) {
		super(message);
	}
}
