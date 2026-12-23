package com.cms.config;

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
		try (var input = DBConnection.class.getResourceAsStream("/db.properties")) {
			if (input == null) {
				throw new IllegalStateException("Properties file '/db.properties' not found on classpath.");
			}
			properties.load(input);
			url = properties.getProperty("db.url");
			user = properties.getProperty("db.user");
			password = properties.getProperty("db.password");
			if (url == null || user == null || password == null) {
				throw new IllegalStateException("Missing database configuration in db.properties.");
			}
		} catch (IllegalStateException e) {
			throw e;
		} catch (Exception e) {
			throw new IllegalStateException("Unable to load database configuration.", e);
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
