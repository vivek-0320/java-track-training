package com.cms.dao;

import java.util.List;
import java.util.Optional;

import com.cms.exception.CourseException;
import com.cms.exception.InvalidFeesException;
import com.cms.model.Course;

public sealed interface CourseDAO permits CourseDAOImpl {

	void addBatchOfCourses(List<Course> courses) throws InvalidFeesException, CourseException;

	void addCourse(Course course) throws InvalidFeesException, CourseException;

	List<Course> getAllCourses() throws CourseException;

	Optional<Course> findCourseById(int courseId) throws CourseException;

	default boolean isCourseExists(int courseId) throws CourseException {
		return findCourseById(courseId).isPresent();
	}
	
	void displayAllCourses() throws CourseException;

}
