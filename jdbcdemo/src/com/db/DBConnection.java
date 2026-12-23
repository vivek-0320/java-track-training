package com.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

	private static DBConnection instance;

	private String url;
	private String user;
	private String password;

	private DBConnection() {
		var properties = new Properties();
		try {
			var input = DBConnection.class.getResourceAsStream("/db.properties");
			if (input == null) {
				throw new IllegalStateException("Properties file not found");
			}
			properties.load(input);
			url = properties.getProperty("db.url");
			user = properties.getProperty("db.user");
			password = properties.getProperty("db.password");
			if (url == null || user == null || password == null) {
				throw new IllegalStateException("Missing configuration");
			}
		} catch (Exception e) {
			System.err.println("Unable to load db");
			e.printStackTrace();
		}
	}

	public static synchronized DBConnection getInstance() {
		if (instance == null) {
			instance = new DBConnection();
		}
		return instance;
	}

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, password);
	}

}
