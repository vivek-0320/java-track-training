package com.factory;

import java.sql.SQLException;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;

public class DAOFactory {
	private DAOFactory() {
		
	}
	
	public static StudentDAO getStudentDAO() throws SQLException {
		return new StudentDAOImpl();
	}
}
