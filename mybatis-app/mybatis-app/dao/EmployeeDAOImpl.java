package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.db.DBConnection;
import com.db.H2Connection;
import com.model.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {
	private DBConnection dbConnection = new H2Connection();
	Connection conn = null;
	PreparedStatement statement;

	@Override
	public void addEmployee(Employee employee) {
		String insertSql = "insert into employee (id,name,salary) values(?,?,?)";

		try {
			conn = dbConnection.getConnection();
			statement = conn.prepareStatement(insertSql);
			statement.setInt(1, employee.getEmpId());
			statement.setString(2, employee.getName());
			statement.setDouble(3, employee.getSalary());
			int rows = statement.executeUpdate();
			System.out.println("Employee Added " + rows);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<Employee> loadEmployees() {
		ArrayList<Employee> al = new ArrayList<>();
		String select = "select * from emaployees";
		try {
			statement = conn.prepareStatement(select);
			ResultSet rs = statement.executeQuery();
			while (rs.next()) {
				al.add(new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3)));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return al;
	}

}
