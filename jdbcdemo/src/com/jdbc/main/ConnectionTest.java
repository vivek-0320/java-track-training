package com.jdbc.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ConnectionTest {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/chubb_db";
		String user = "vivek";
		String pw = "1234";

		Connection conn = DriverManager.getConnection(url, user, pw);
		System.out.println("Connnected");

//		String dataInsert = "insert into students(name,course) values('sumit','java')";
//		Statement stmt = conn.createStatement();
//		int value = stmt.executeUpdate(dataInsert);
//		if (value > 0) {
//			System.out.println("User Added");
//		}
		String dataInsert = "insert into students(name,course) values(?,?)";
		PreparedStatement pst = conn.prepareStatement(dataInsert);
//		pst.setString(1, "sunny");
//		pst.setString(2, "SQLA");
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter name: ");
		String name = sc.nextLine();
		System.out.print("Enter course: ");
		String course = sc.nextLine();
		pst.setString(1, name);
		pst.setString(2, course);
		int value = pst.executeUpdate();
		if (value > 0) {
			System.out.println("User Added");
		}

	}
}
