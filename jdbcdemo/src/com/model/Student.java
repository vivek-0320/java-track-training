package com.model;

public record Student(int id, String name, String course) {
	public Student(String name, String course) {
		this(0, name, course);
	}
}