package com.cms.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.cms.exception.*;
import com.cms.model.CourseStatus;
import com.cms.model.Enrollment;

public final class EnrollmentDAOImpl implements EnrollmentDAO {

	private final Connection conn;
	private final CourseDAO courseDAO;
	private final StudentDAO studentDAO;

	private record EnrolledCourseView(int courseId, String courseName, double fees, LocalDate enrollmentDate,
			String status) {
		String format() {
			return "Course ID: %d, Name: %s, Fees: %.2f, Enrolled On: %s, Status: %s".formatted(courseId, courseName,
					fees, enrollmentDate, status);
		}
	}

	private record EnrolledStudentView(int studentId, String studentName, String email, LocalDate enrollmentDate,
			String status) {
		String format() {
			return "Student ID: %d, Name: %s, Email: %s, Enrolled On: %s, Status: %s".formatted(studentId, studentName,
					email, enrollmentDate, status);
		}
	}

	public EnrollmentDAOImpl(Connection conn, CourseDAO courseDAO, StudentDAO studentDAO) {
		this.conn = conn;
		this.courseDAO = courseDAO;
		this.studentDAO = studentDAO;
	}

	private void validateStudentAndCourseExist(int studentId, int courseId) throws StudentException, CourseException {
		if (!studentDAO.isStudentExists(studentId)) {
			throw new StudentException("Student with ID " + studentId + " does not exist.");
		}
		if (!courseDAO.isCourseExists(courseId)) {
			throw new CourseException("Course with ID " + courseId + " does not exist.");
		}
	}

	@Override
	public Optional<Enrollment> findEnrollment(int studentId, int courseId) throws EnrollmentException {
		var sql = "SELECT enrollment_id, student_id, course_id, enrollment_date, status FROM enrollments WHERE student_id = ? AND course_id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, studentId);
			pstmt.setInt(2, courseId);
			try (var rs = pstmt.executeQuery()) {
				if (rs.next()) {
					LocalDate enrollmentDate = Optional.ofNullable(rs.getDate("enrollment_date")).map(Date::toLocalDate)
							.orElse(null);
					String rawStatus = rs.getString("status");
					CourseStatus status = CourseStatus.fromString(rawStatus).orElseThrow(
							() -> new EnrollmentException("Unknown enrollment status in DB: " + rawStatus));
					return Optional.of(new Enrollment(rs.getInt("enrollment_id"), rs.getInt("student_id"),
							rs.getInt("course_id"), enrollmentDate, status));
				}
			}
			return Optional.empty();
		} catch (SQLException e) {
			throw new EnrollmentException("Error retrieving enrollment record.", e);
		}
	}

	@Override
	public void enrollStudentInCourse(int studentId, int courseId)
			throws SameCourseException, StudentException, CourseException, EnrollmentException {
		validateStudentAndCourseExist(studentId, courseId);
		if (findEnrollment(studentId, courseId).isPresent()) {
			throw new SameCourseException(
					"Student with ID " + studentId + " is already enrolled in course with ID " + courseId);
		}
		var sql = "INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (?, ?, ?, ?)";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, studentId);
			pstmt.setInt(2, courseId);
			pstmt.setDate(3, Date.valueOf(LocalDate.now()));
			pstmt.setString(4, CourseStatus.ACTIVE.name());
			var rowsAffected = pstmt.executeUpdate();
			System.out.println("Student enrolled successfully. Rows affected: " + rowsAffected);
		} catch (SQLException e) {
			throw new EnrollmentException("Error enrolling student in course.", e);
		}
	}

	@Override
	public void changeEnrollmentStatus(int studentId, int courseId, CourseStatus newStatus)
			throws EnrollmentException, StudentException, CourseException {
		if (newStatus == null) {
			throw new EnrollmentException("New enrollment status cannot be null.");
		}
		validateStudentAndCourseExist(studentId, courseId);
		Enrollment enrollment = findEnrollment(studentId, courseId).orElseThrow(() -> new EnrollmentException(
				"Enrollment does not exist for student ID " + studentId + " and course ID " + courseId));
		if (enrollment.status() == newStatus) {
			throw new EnrollmentException("Enrollment is already in status: " + newStatus);
		}
		var sql = "UPDATE enrollments SET status = ? WHERE student_id = ? AND course_id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, newStatus.name());
			pstmt.setInt(2, studentId);
			pstmt.setInt(3, courseId);
			var rowsAffected = pstmt.executeUpdate();
			System.out.println("Enrollment status updated successfully. Rows affected: " + rowsAffected);
		} catch (SQLException e) {
			throw new EnrollmentException("Error updating enrollment status.", e);
		}
	}

	@Override
	public void cancelEnrollment(int studentId, int courseId)
			throws EnrollmentException, StudentException, CourseException {
		validateStudentAndCourseExist(studentId, courseId);
		Enrollment enrollment = findEnrollment(studentId, courseId).orElseThrow(() -> new EnrollmentException(
				"Enrollment does not exist for student ID " + studentId + " and course ID " + courseId));
		if (enrollment.status() == CourseStatus.CANCELLED) {
			throw new EnrollmentException(
					"Enrollment is already cancelled for student ID " + studentId + " and course ID " + courseId);
		}
		var sql = "UPDATE enrollments SET status = ? WHERE student_id = ? AND course_id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, CourseStatus.CANCELLED.name());
			pstmt.setInt(2, studentId);
			pstmt.setInt(3, courseId);
			var rowsAffected = pstmt.executeUpdate();
			System.out.println("Enrollment cancelled successfully. Rows affected: " + rowsAffected);
		} catch (SQLException e) {
			throw new EnrollmentException("Error cancelling enrollment.", e);
		}
	}

	@Override
	public void displayAllCoursesForStudent(int studentId) throws StudentException {
		if (!studentDAO.isStudentExists(studentId)) {
			throw new StudentException("Student with ID " + studentId + " does not exist.");
		}
		var sql = "SELECT c.course_id, c.course_name, c.fees, e.enrollment_date, e.status FROM courses c "
				+ "JOIN enrollments e ON c.course_id = e.course_id WHERE e.student_id = ?";
		List<EnrolledCourseView> courses = new ArrayList<>();
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, studentId);
			try (var rs = pstmt.executeQuery()) {
				while (rs.next()) {
					LocalDate enrollmentDate = Optional.ofNullable(rs.getDate("enrollment_date")).map(Date::toLocalDate)
							.orElse(null);
					courses.add(new EnrolledCourseView(rs.getInt("course_id"), rs.getString("course_name"),
							rs.getDouble("fees"), enrollmentDate, rs.getString("status")));
				}
			}
		} catch (SQLException e) {
			throw new StudentException("Error displaying courses for student ID: " + studentId, e);
		}

		System.out.println("Courses for Student ID: " + studentId);
		if (courses.isEmpty()) {
			System.out.println("No courses found for Student ID: " + studentId);
			return;
		}
		courses.stream().map(EnrolledCourseView::format).forEach(System.out::println);
	}

	@Override
	public void displayAllStudentsForCourse(int courseId) throws CourseException {
		if (!courseDAO.isCourseExists(courseId)) {
			throw new CourseException("Course with ID " + courseId + " does not exist.");
		}
		var sql = "SELECT s.id, s.name, s.email, e.enrollment_date, e.status FROM students s "
				+ "JOIN enrollments e ON s.id = e.student_id WHERE e.course_id = ?";
		List<EnrolledStudentView> students = new ArrayList<>();
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, courseId);
			try (var rs = pstmt.executeQuery()) {
				while (rs.next()) {
					LocalDate enrollmentDate = Optional.ofNullable(rs.getDate("enrollment_date")).map(Date::toLocalDate)
							.orElse(null);
					students.add(new EnrolledStudentView(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
							enrollmentDate, rs.getString("status")));
				}
			}
		} catch (SQLException e) {
			throw new CourseException("Error displaying students for course ID: " + courseId, e);
		}

		System.out.println("Students for Course ID: " + courseId);
		if (students.isEmpty()) {
			System.out.println("No students found for Course ID: " + courseId);
			return;
		}
		students.stream().map(EnrolledStudentView::format).forEach(System.out::println);
	}

	@Override
	public void displayTotalFeesForStudent(int studentId) throws StudentException {
		if (!studentDAO.isStudentExists(studentId)) {
			throw new StudentException("Student with ID " + studentId + " does not exist.");
		}
		var sql = "SELECT COALESCE(SUM(c.fees), 0) AS total_fees FROM courses c "
				+ "JOIN enrollments e ON c.course_id = e.course_id WHERE e.student_id = ? AND e.status = 'ACTIVE'";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, studentId);
			try (var rs = pstmt.executeQuery()) {
				if (rs.next()) {
					double totalFees = rs.getDouble("total_fees");
					System.out.printf("Total Active Fees for Student ID %d: %.2f%n", studentId, totalFees);
				}
			}
		} catch (SQLException e) {
			throw new StudentException("Error calculating total fees for student ID: " + studentId, e);
		}
	}

	@Override
	public void displayAllEnrollments() throws EnrollmentException {
		var sql = "SELECT e.enrollment_id, s.id AS student_id, s.name AS student_name, c.course_id, c.course_name, e.enrollment_date, e.status "
				+ "FROM enrollments e " + "JOIN students s ON e.student_id = s.id "
				+ "JOIN courses c ON e.course_id = c.course_id";
		try (var pstmt = conn.prepareStatement(sql); var rs = pstmt.executeQuery()) {
			System.out.printf("%-15s %-10s %-20s %-10s %-30s %-15s %-10s%n", "Enrollment ID", "Student ID",
					"Student Name", "Course ID", "Course Name", "Enrollment Date", "Status");
			System.out.println(
					"---------------------------------------------------------------------------------------------------------------");
			while (rs.next()) {
				System.out.printf("%-15d %-10d %-20s %-10d %-30s %-15s %-10s%n", rs.getInt("enrollment_id"),
						rs.getInt("student_id"), rs.getString("student_name"), rs.getInt("course_id"),
						rs.getString("course_name"),
						Optional.ofNullable(rs.getDate("enrollment_date")).map(Date::toLocalDate).orElse(null),
						rs.getString("status"));
			}
		} catch (SQLException e) {
			throw new EnrollmentException("Error displaying all enrollments.", e);
		}
	}

}
