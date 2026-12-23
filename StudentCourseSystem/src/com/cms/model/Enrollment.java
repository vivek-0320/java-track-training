package com.cms.model;

import java.time.LocalDate;

public record Enrollment(int enrollmentId, int studentId, int courseId, LocalDate enrollmentDate, CourseStatus status) {
	public Enrollment(int studentId, int courseId, LocalDate enrollmentDate, CourseStatus status) {
		this(0, studentId, courseId, enrollmentDate, status);
	}

}
