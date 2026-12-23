package com.main;

import java.sql.SQLException;
import java.util.Scanner;

import com.exception.StudentException;
import com.factory.DAOFactory;
import com.model.Student;

public class Main {
	public static void main(String[] args) {
		try (var sc = new Scanner(System.in)) {
			var studentDAO = DAOFactory.getStudentDAO();
			var running = true;

			while (running) {
				System.out.println("\n=== Student Management Menu ===");
				System.out.println("1. Add Student");
				System.out.println("2. View All Students");
				System.out.println("3. Find Student by ID");
				System.out.println("4. Update Student Name");
				System.out.println("5. Update Student Course");
				System.out.println("6. Update Student Name & Course");
				System.out.println("7. Delete Student by ID");
				System.out.println("8. Exit");
				System.out.print("Enter your choice: ");

				int choice;
				try {
					choice = Integer.parseInt(sc.nextLine().trim());
				} catch (NumberFormatException e) {
					System.out.println("Please enter a valid number (1-8).");
					continue;
				}

				try {
					switch (choice) {
					case 1 -> {
						System.out.print("Enter name: ");
						var name = sc.nextLine().trim();
						System.out.print("Enter course: ");
						var course = sc.nextLine().trim();
						studentDAO.addStudent(new Student(name, course));
					}
					case 2 -> studentDAO.selectAll();
					case 3 -> {
						System.out.print("Enter student ID: ");
						var id = Integer.parseInt(sc.nextLine().trim());
						studentDAO.selectById(id);
					}
					case 4 -> {
						System.out.print("Enter student ID: ");
						var id = Integer.parseInt(sc.nextLine().trim());
						System.out.print("Enter new name: ");
						var name = sc.nextLine().trim();
						studentDAO.updateName(id, name);
					}
					case 5 -> {
						System.out.print("Enter student ID: ");
						var id = Integer.parseInt(sc.nextLine().trim());
						System.out.print("Enter new course: ");
						var course = sc.nextLine().trim();
						studentDAO.updateCourse(id, course);
					}
					case 6 -> {
						System.out.print("Enter student ID: ");
						var id = Integer.parseInt(sc.nextLine().trim());
						System.out.print("Enter new name: ");
						var name = sc.nextLine().trim();
						System.out.print("Enter new course: ");
						var course = sc.nextLine().trim();
						studentDAO.updateAll(id, name, course);
					}
					case 7 -> {
						System.out.print("Enter student ID to delete: ");
						var id = Integer.parseInt(sc.nextLine().trim());
						studentDAO.deleteById(id);
					}
					case 8 -> {
						running = false;
						System.out.println("Exiting...");
					}
					default -> System.out.println("Invalid choice. Please select 1-8.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Invalid ID format. Please enter a numeric ID.");
				} catch (StudentException e) {
					System.err.println("Error: " + e.getMessage());
				}
			}
		} catch (SQLException e) {
			System.err.println("Database connection failed: " + e.getMessage());
		}
	}
}