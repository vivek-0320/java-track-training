package com.dao;

import java.util.List;

import com.model.Employee;
import com.model.Student;

public interface StudentMapper {
	public void addStudent(Student student);
	public List<Student> findAll();
}
