package com.cms.exception;

public class CourseException extends Exception {
	public CourseException(String message) {
		super(message);
	}

	public CourseException(String message, Throwable cause) {
		super(message, cause);
	}

}
