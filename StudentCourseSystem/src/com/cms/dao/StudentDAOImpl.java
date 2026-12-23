package com.cms.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.cms.exception.StudentException;
import com.cms.model.Student;

public final class StudentDAOImpl implements StudentDAO {

	private final Connection conn;

	public StudentDAOImpl(Connection conn) {
		this.conn = conn;
	}

	@Override
	public void addBatchOfStudents(List<Student> students) throws StudentException {
		if (students == null || students.isEmpty()) {
			return;
		}
		var sql = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
		boolean previousAutoCommit = true;
		try {
			previousAutoCommit = conn.getAutoCommit();
			conn.setAutoCommit(false);
			try (var pstmt = conn.prepareStatement(sql)) {
				for (Student student : students) {
					pstmt.setInt(1, student.id());
					pstmt.setString(2, student.name());
					pstmt.setString(3, student.email());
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
			throw new StudentException("Error adding batch of students.", e);
		} finally {
			try {
				conn.setAutoCommit(previousAutoCommit);
			} catch (SQLException e) {
				System.err.println("Error restoring auto-commit: " + e.getMessage());
			}
		}
	}

	@Override
	public void addStudent(Student student) throws StudentException {
		if (student == null) {
			throw new StudentException("Student cannot be null.");
		}
		var sql = "INSERT INTO students (id, name, email) VALUES (?, ?, ?)";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, student.id());
			pstmt.setString(2, student.name());
			pstmt.setString(3, student.email());
			var rowsAffected = pstmt.executeUpdate();
			System.out.println("Student added successfully. Rows affected: " + rowsAffected);
		} catch (SQLException e) {
			throw new StudentException("Error adding student with ID: " + student.id(), e);
		}
	}

	@Override
	public List<Student> getAllStudents() throws StudentException {
		var sql = "SELECT id, name, email FROM students";
		var students = new ArrayList<Student>();
		try (var pstmt = conn.prepareStatement(sql); var rs = pstmt.executeQuery()) {
			while (rs.next()) {
				students.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
			}
			return List.copyOf(students);
		} catch (SQLException e) {
			throw new StudentException("Error retrieving students.", e);
		}
	}

	@Override
	public Optional<Student> findStudentById(int studentId) throws StudentException {
		var sql = "SELECT id, name, email FROM students WHERE id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, studentId);
			try (var rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return Optional.of(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("email")));
				}
			}
			return Optional.empty();
		} catch (SQLException e) {
			throw new StudentException("Error finding student with ID: " + studentId, e);
		}
	}

	@Override
	public void displayAllStudents() throws StudentException {
		List<Student> students = getAllStudents();
		if (students.isEmpty()) {
			System.out.println("No students found.");
		} else {
			System.out.println("List of Students:");
			students.forEach(student -> System.out.printf("ID: %d, Name: %s, Email: %s%n", student.id(), student.name(),
					student.email()));
		}

	}

}
