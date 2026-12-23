package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectDemo {

	public static void main(String[] args) {
		 
			
			String URL="jdbc:h2:~/test;AUTO_SERVER=TRUE";
			String username="sa";
			String password="";
			String insertSql="select * from employee";
			try {
			Connection connection= DriverManager.getConnection(URL,username,password);
			 
			PreparedStatement ps= connection.prepareStatement(insertSql);
			ResultSet resultSet= ps.executeQuery();
			while (resultSet.next()) {
				System.out.println(resultSet.getInt(1) + " "+ resultSet.getString(2));
			}
			 
			connection.close();
			}catch (Exception e) {
				e.printStackTrace();
			}
			
		}

	}


