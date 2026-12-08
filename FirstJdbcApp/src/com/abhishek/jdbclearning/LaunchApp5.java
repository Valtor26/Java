package com.abhishek.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LaunchApp5 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver"); // load the driver
		
		// Establish the connection
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String user = "root";
		String password = "root26";
		Connection connect = DriverManager.getConnection(url, user, password);
		
		Statement statement = connect.createStatement();
		
		String sql = "Select * from studentinfo";
		boolean status = statement.execute(sql);
		
		if(status) {
			ResultSet rs = statement.getResultSet();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3) + " | " + rs.getString(4));
			}
		} else {
			int rowsAffected = statement.getUpdateCount();
			if(rowsAffected == 0) {
				System.out.println("Operation failed");
			} else {
				System.out.println("Operation successfull");
			}
		}
		
		statement.close();
		connect.close();
	}

}
