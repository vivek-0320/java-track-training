package com.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import com.db.DBConnection;
import com.exception.StudentException;
import com.model.Student;

public final class StudentDAOImpl implements StudentDAO {

	private final Connection conn;

	public StudentDAOImpl() throws SQLException {
		this.conn = DBConnection.getInstance().getConnection();
	}

	@Override
	public void addStudent(Student student) throws StudentException {
		var dataInsert = "INSERT INTO students(name, course) VALUES (?, ?)";
		try (var pst = conn.prepareStatement(dataInsert)) {
			pst.setString(1, student.name());
			pst.setString(2, student.course());
			var rows = pst.executeUpdate();
			if (rows > 0) {
				System.out.println("\nUser added...");
			} else {
				throw new StudentException("Could not add student");
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to insert student");
		}
	}

	@Override
	public void selectAll() throws StudentException {
		var sql = "SELECT id, name, course FROM students";
		var students = new ArrayList<Student>();

		try (var selectAllStmt = conn.prepareStatement(sql); var resultSet = selectAllStmt.executeQuery()) {

			while (resultSet.next()) {
				var id = resultSet.getInt("id");
				var name = resultSet.getString("name");
				var course = resultSet.getString("course");
				students.add(new Student(id, name, course));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to resolve select all query");
		}

		if (students.isEmpty()) {
			System.out.println("No student records found.");
			return;
		}

		System.out.println("\nAll records:");
		System.out.printf("%-5s | %-15s | %-15s%n", "ID", "Name", "Course");
		System.out.println("-----------------------------------------");
		students.forEach(s -> System.out.printf("%-5d | %-15s | %-15s%n", s.id(), s.name(), s.course()));
	}

	@Override
	public void selectById(int id) throws StudentException {
		var sql = "SELECT id, name, course FROM students WHERE id = ?";
		try (var pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, id);

			try (var resultSet = pstmt.executeQuery()) {
				if (resultSet.next()) {
					var name = resultSet.getString("name");
					var course = resultSet.getString("course");
					System.out.println("\nRequired record:");
					System.out.printf("%-5s | %-15s | %-15s%n", "ID", "Name", "Course");
					System.out.println("-----------------------------------------");
					System.out.printf("%-5d | %-15s | %-15s%n", id, name, course);
				} else {
					throw new StudentException("No student found with ID: " + id);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to select user");
		}
	}

	@Override
	public void deleteById(int id) throws StudentException {
		var deleteSql = "DELETE FROM students WHERE id = ?";
		try (var pstmt = conn.prepareStatement(deleteSql)) {
			pstmt.setInt(1, id);
			var rows = pstmt.executeUpdate();
			if (rows > 0) {
				System.out.println("\nUser deleted successfully");
			} else {
				throw new StudentException("No student found with ID: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to delete user");
		}
	}

	@Override
	public void updateName(int id, String name) throws StudentException {
		var updateSql = "UPDATE students SET name = ? WHERE id = ?";
		try (var pstmt = conn.prepareStatement(updateSql)) {
			pstmt.setString(1, name);
			pstmt.setInt(2, id);
			var rows = pstmt.executeUpdate();
			if (rows > 0) {
				System.out.println("\nUser updated successfully");
			} else {
				throw new StudentException("No student found with ID: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to update user");
		}
	}

	@Override
	public void updateCourse(int id, String course) throws StudentException {
		var updateSql = "UPDATE students SET course = ? WHERE id = ?";
		try (var pstmt = conn.prepareStatement(updateSql)) {
			pstmt.setString(1, course);
			pstmt.setInt(2, id);
			var rows = pstmt.executeUpdate();
			if (rows > 0) {
				System.out.println("\nUser updated successfully");
			} else {
				throw new StudentException("No student found with ID: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to update user");
		}
	}

	@Override
	public void updateAll(int id, String name, String course) throws StudentException {
		var updateSql = "UPDATE students SET name = ?, course = ? WHERE id = ?";
		try (var pstmt = conn.prepareStatement(updateSql)) {
			pstmt.setString(1, name);
			pstmt.setString(2, course);
			pstmt.setInt(3, id);
			var rows = pstmt.executeUpdate();
			if (rows > 0) {
				System.out.println("\nUser updated successfully");
			} else {
				throw new StudentException("No student found with ID: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new StudentException("Unable to update user");
		}
	}
}