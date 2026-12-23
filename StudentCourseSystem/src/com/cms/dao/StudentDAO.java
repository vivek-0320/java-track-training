package com.cms.dao;

import java.util.List;
import java.util.Optional;

import com.cms.exception.StudentException;
import com.cms.model.Student;

public sealed interface StudentDAO permits StudentDAOImpl {

	void addBatchOfStudents(List<Student> students) throws StudentException;

	void addStudent(Student student) throws StudentException;

	List<Student> getAllStudents() throws StudentException;

	Optional<Student> findStudentById(int studentId) throws StudentException;

	default boolean isStudentExists(int studentId) throws StudentException {
		return findStudentById(studentId).isPresent();
	}

	void displayAllStudents() throws StudentException;
}
