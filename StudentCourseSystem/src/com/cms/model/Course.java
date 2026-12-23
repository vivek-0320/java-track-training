package com.cms.model;

public record Course(int courseId, String courseName, double fees) {
	public Course(String courseName, double fees) {
		this(0, courseName, fees);
	}
}
