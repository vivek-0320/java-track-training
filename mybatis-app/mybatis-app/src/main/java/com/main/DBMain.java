package com.main;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.dao.DBUtil;
import com.dao.EmployeeMapper;
import com.dao.StudentMapper;
import com.model.Employee;
import com.model.Student;

public class DBMain {

	public static void main(String[] args) {

		SqlSession session = DBUtil.getFactory().openSession();

//	EmployeeMapper employee= session.getMapper(EmployeeMapper.class);
//	employee.addEmp(new Employee(201,"Rohan", 3450));
//	
//	List<Employee> employees= employee.findAll();
//	for(Employee emp: employees) {
//		System.out.println(emp);
//	}
//	session.commit();
//	System.out.println("added");

		StudentMapper student = session.getMapper(StudentMapper.class);
//	student.addStudent(new Student("Lappu","c++"));
		List<Student> studs = student.findAll();
		studs.forEach(System.out::println);
		session.commit();
		System.out.println("added");

	}

}
