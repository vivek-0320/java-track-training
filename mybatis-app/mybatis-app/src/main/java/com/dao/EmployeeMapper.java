package com.dao;

import java.util.List;

import com.model.Employee;

public interface EmployeeMapper {

	public void addEmp(Employee employee);
	public List<Employee> findAll();
}
