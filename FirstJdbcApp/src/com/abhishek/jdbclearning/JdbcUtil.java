package com.abhishek.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {
	static 
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() throws SQLException 
	{	
		String url = "jdbc:mysql://localhost:3306/jdbclearning";
		String name = "root";
		String password = "root26";
		
		return DriverManager.getConnection(url, name, password);
	}
	
	public static void closeConnection(Connection connect, Statement statement) throws SQLException 
	{
		statement.close();
		connect.close();
	}
}
