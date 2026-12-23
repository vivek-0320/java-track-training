package com.dao;

import java.sql.SQLException;

import com.exception.StudentException;
import com.model.Student;

public sealed interface StudentDAO permits StudentDAOImpl {

	public void addStudent(Student student) throws StudentException;

	public void selectAll() throws StudentException;

	public void selectById(int id) throws StudentException;

	public void updateName(int id, String name) throws StudentException;

	public void updateCourse(int id, String course) throws StudentException;

	public void updateAll(int id, String name, String course) throws StudentException;

	public void deleteById(int id) throws StudentException;
}
