package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class H2Connection implements DBConnection{
	private static final String URL="jdbc:h2:~/test;AUTO_SERVER=TRUE";
	private static final String username="sa";
	private static final String password="";

	@Override
	public Connection getConnection() {
		 
		try {
			return DriverManager.getConnection(URL,username,password);
		}catch (Exception e) {
			 throw new RuntimeException("Unable to connect");
		}
		 
	}

}
