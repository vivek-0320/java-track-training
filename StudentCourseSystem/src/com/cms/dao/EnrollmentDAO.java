package com.cms.dao;

import java.util.Optional;

import com.cms.exception.*;
import com.cms.model.CourseStatus;
import com.cms.model.Enrollment;

public sealed interface EnrollmentDAO permits EnrollmentDAOImpl {

	Optional<Enrollment> findEnrollment(int studentId, int courseId) throws EnrollmentException;

	void enrollStudentInCourse(int studentId, int courseId)
			throws SameCourseException, StudentException, CourseException, EnrollmentException;

	void changeEnrollmentStatus(int studentId, int courseId, CourseStatus newStatus)
			throws EnrollmentException, StudentException, CourseException;

	void cancelEnrollment(int studentId, int courseId) throws EnrollmentException, StudentException, CourseException;

	void displayAllCoursesForStudent(int studentId) throws StudentException;

	void displayAllStudentsForCourse(int courseId) throws CourseException;

	void displayTotalFeesForStudent(int studentId) throws StudentException;
	
	void displayAllEnrollments() throws EnrollmentException;

}
