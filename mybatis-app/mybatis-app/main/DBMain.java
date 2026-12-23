package com.main;

import java.util.List;

import com.dao.EmployeeDAO;
import com.dao.EmployeeDAOImpl;
import com.model.Employee;

public class DBMain {

	public static void main(String[] args) {
		 
		Employee employee= new Employee(101,"Sumit",34567);
		
		EmployeeDAO dao= new EmployeeDAOImpl();
		//dao.addEmployee(employee);
		List<Employee> al= dao.loadEmployees();
		
		for (Employee em:al) {
			System.out.println(em);
		}

	}

}
