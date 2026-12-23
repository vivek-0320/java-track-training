package com.cms.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.cms.exception.CourseException;
import com.cms.exception.InvalidFeesException;
import com.cms.model.Course;

public final class CourseDAOImpl implements CourseDAO {

	private final Connection conn;

	public CourseDAOImpl(Connection conn) {
		this.conn = conn;
	}

	private void validateCourse(Course course) throws InvalidFeesException, CourseException {
		if (course == null) {
			throw new CourseException("Course cannot be null.");
		}
		if (course.courseName() == null || course.courseName().isBlank()) {
			throw new CourseException("Course name cannot be blank.");
		}
		if (course.fees() <= 0) {
			throw new InvalidFeesException("Course fees must be greater than zero for course: " + course.courseName());
		}
	}

	@Override
	public void addBatchOfCourses(List<Course> courses) throws InvalidFeesException, CourseException {
		if (courses == null || courses.isEmpty()) {
			return;
		}
		for (Course course : courses) {
			validateCourse(course);
		}
		var sql = "INSERT INTO courses (course_name, fees) VALUES (?, ?)";
		boolean previousAutoCommit = true;
		try {
			previousAutoCommit = conn.getAutoCommit();
			conn.setAutoCommit(false);
			try (var pstmt = conn.prepareStatement(sql)) {
				for (Course course : courses) {
					pstmt.setString(1, course.courseName().trim());
					pstmt.setDouble(2, course.fees());
					pstmt.addBatch();
				}
				var rowsAffected = pstmt.executeBatch();
				conn.commit();
				System.out.println("Batch insert completed. Rows affected: " + rowsAffected.length);
			}
		} catch (SQLException e) {
			try {
				conn.rollback();
			} catch (SQLException rollbackEx) {
				e.addSuppressed(rollbackEx);
			}
			throw new CourseException("Error adding batch of courses.", e);
		} finally {
			try {
				conn.setAutoCommit(previousAutoCommit);
			} catch (SQLException e) {
				System.err.println("Error restoring auto-commit: " + e.getMessage());
			}
		}
	}

	@Override
	public void addCourse(Course course) throws InvalidFeesException, CourseException {
		validateCourse(course);
		var sql = "INSERT INTO courses (course_name, fees) VALUES (?, ?)";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, course.courseName().trim());
			pstmt.setDouble(2, course.fees());
			var rowsAffected = pstmt.executeUpdate();
			System.out.println("Course added successfully. Rows affected: " + rowsAffected);
		} catch (SQLException e) {
			throw new CourseException("Error adding course: " + course.courseName(), e);
		}
	}

	@Override
	public List<Course> getAllCourses() throws CourseException {
		var sql = "SELECT course_id, course_name, fees FROM courses";
		var courses = new ArrayList<Course>();
		try (var pstmt = conn.prepareStatement(sql); var rs = pstmt.executeQuery()) {
			while (rs.next()) {
				courses.add(new Course(rs.getInt("course_id"), rs.getString("course_name"), rs.getDouble("fees")));
			}
			return List.copyOf(courses);
		} catch (SQLException e) {
			throw new CourseException("Error retrieving courses.", e);
		}
	}

	@Override
	public Optional<Course> findCourseById(int courseId) throws CourseException {
		var sql = "SELECT course_id, course_name, fees FROM courses WHERE course_id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, courseId);
			try (var rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return Optional
							.of(new Course(rs.getInt("course_id"), rs.getString("course_name"), rs.getDouble("fees")));
				}
			}
			return Optional.empty();
		} catch (SQLException e) {
			throw new CourseException("Error finding course with ID: " + courseId, e);
		}
	}

	@Override
	public void displayAllCourses() throws CourseException {
		List<Course> courses = getAllCourses();
		if (courses.isEmpty()) {
			System.out.println("No courses available.");
			return;
		}
		System.out.printf("%-10s %-30s %-10s%n", "Course ID", "Course Name", "Fees");
		System.out.println("--------------------------------------------------------");
		for (Course course : courses) {
			System.out.printf("%-10d %-30s %-10.2f%n", course.courseId(), course.courseName(), course.fees());
		}

	}

}
