package com.cms.exception;

public class InvalidFeesException extends Exception {
	public InvalidFeesException(String message) {
		super(message);
	}

	public InvalidFeesException(String message, Throwable cause) {
		super(message, cause);
	}

}
