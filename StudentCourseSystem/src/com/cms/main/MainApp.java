package com.cms.main;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.cms.config.DBConnection;
import com.cms.dao.*;
import com.cms.model.*;
import com.cms.exception.*;

public class MainApp {

	private static int readInt(Scanner scanner, String prompt) {
		while (true) {
			System.out.print(prompt);
			String input = scanner.nextLine().trim();
			try {
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid integer. Please try again.");
			}
		}
	}

	private static double readDouble(Scanner scanner, String prompt) {
		while (true) {
			System.out.print(prompt);
			String input = scanner.nextLine().trim();
			try {
				return Double.parseDouble(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Please try again.");
			}
		}
	}

	private static String readString(Scanner scanner, String prompt) {
		System.out.print(prompt);
		return scanner.nextLine().trim();
	}

	public static void addCourse(CourseDAO courseDAO, Scanner scanner) throws InvalidFeesException, CourseException {
		String courseName = readString(scanner, "Enter course name: ");
		double fees = readDouble(scanner, "Enter course fees: ");
		courseDAO.addCourse(new Course(courseName, fees));
	}

	public static void enrollStudent(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws SameCourseException, StudentException, CourseException, EnrollmentException {
		int studentId = readInt(scanner, "Enter student ID: ");
		int courseId = readInt(scanner, "Enter course ID: ");
		enrollmentDAO.enrollStudentInCourse(studentId, courseId);
	}

	public static void changeEnrollmentStatus(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws EnrollmentException, StudentException, CourseException {
		int studentId = readInt(scanner, "Enter student ID: ");
		int courseId = readInt(scanner, "Enter course ID: ");
		String validStatuses = Arrays.stream(CourseStatus.values()).map(Enum::name).collect(Collectors.joining(", "));
		String statusInput = readString(scanner, "Enter new status (" + validStatuses + "): ");
		CourseStatus newStatus = CourseStatus.fromString(statusInput).orElseThrow(() -> new EnrollmentException(
				"Invalid status '" + statusInput + "'. Allowed values: " + validStatuses));
		enrollmentDAO.changeEnrollmentStatus(studentId, courseId, newStatus);
	}

	public static void cancelEnrollment(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws EnrollmentException, StudentException, CourseException {
		int studentId = readInt(scanner, "Enter student ID: ");
		int courseId = readInt(scanner, "Enter course ID: ");
		enrollmentDAO.cancelEnrollment(studentId, courseId);
	}

	public static void displayAllCoursesForStudent(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws StudentException {
		int studentId = readInt(scanner, "Enter student ID: ");
		enrollmentDAO.displayAllCoursesForStudent(studentId);
	}

	public static void displayAllStudentsForCourse(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws CourseException {
		int courseId = readInt(scanner, "Enter course ID: ");
		enrollmentDAO.displayAllStudentsForCourse(courseId);
	}

	public static void displayTotalFeesForStudent(EnrollmentDAO enrollmentDAO, Scanner scanner)
			throws StudentException {
		int studentId = readInt(scanner, "Enter student ID: ");
		enrollmentDAO.displayTotalFeesForStudent(studentId);
	}

	public static void main(String[] args) {
		try (Connection conn = DBConnection.getInstance().getConnection(); Scanner scanner = new Scanner(System.in)) {

			System.out.println("Database connection established successfully.");
			System.out.println("------------------------------------------------");

			StudentDAO studentDAO = new StudentDAOImpl(conn);
			CourseDAO courseDAO = new CourseDAOImpl(conn);
			EnrollmentDAO enrollmentDAO = new EnrollmentDAOImpl(conn, courseDAO, studentDAO);

			String menu = """
					
					1. Add a new course
					2. Enrol an existing student into a course
					3. Change the student's course enrollment status
					4. Cancel an enrollment
					5. Display all courses enrolled by a particular student
					6. Display all students enrolled in a particular course
					7. Display the total fees associated with a student's active enrollments
					8. Display All Students
					9. Display All Courses
					10. Display All Enrollments
					11. Exit
					----------------------------------------------
					Enter your choice (1-11): """;

			int choice = 0;
			try {
				do {
					choice = readInt(scanner, menu);

					switch (choice) {
					case 1 -> addCourse(courseDAO, scanner);
					case 2 -> enrollStudent(enrollmentDAO, scanner);
					case 3 -> changeEnrollmentStatus(enrollmentDAO, scanner);
					case 4 -> cancelEnrollment(enrollmentDAO, scanner);
					case 5 -> displayAllCoursesForStudent(enrollmentDAO, scanner);
					case 6 -> displayAllStudentsForCourse(enrollmentDAO, scanner);
					case 7 -> displayTotalFeesForStudent(enrollmentDAO, scanner);
					case 8 -> studentDAO.displayAllStudents();
					case 9 -> courseDAO.displayAllCourses();
					case 10 -> enrollmentDAO.displayAllEnrollments();
					case 11 -> System.out.println("Exiting the application...");
					default -> System.out.println("Invalid choice. Please enter a number between 1 and 8.");
					}

				} while (choice != 11);

			} catch (InvalidFeesException | SameCourseException | StudentException | CourseException
					| EnrollmentException e) {
				System.err.println("Error: " + e.getMessage());
			}
		} catch (SQLException e) {
			System.err.println("Database connection error: " + e.getMessage());
		} catch (IllegalStateException e) {
			System.err.println("Configuration error: " + e.getMessage());
		}
	}
}
