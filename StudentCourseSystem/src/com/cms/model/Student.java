package com.cms.model;

public record Student(int id, String name, String email) {
	public Student(String name, String email) {
		this(0, name, email);
	}
}
