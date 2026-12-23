package com.cms.exception;

public class SameCourseException extends Exception {
	public SameCourseException(String message) {
		super(message);
	}

	public SameCourseException(String message, Throwable cause) {
		super(message, cause);
	}

}
