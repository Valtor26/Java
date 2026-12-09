package com.abhishek.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LaunchApp6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection connect = null;
		Statement statement = null;
		PreparedStatement pstmnt = null;
		
		try 
		{	connect = JdbcUtil.getConnection();
			statement = connect.createStatement();
			
			String query = "INSERT INTO studentinfo(id,sname,sage,scity) VALUES(?,?,?,?)";
			pstmnt = connect.prepareStatement(query);
			
			System.out.println("Please enter the following details to be stored in DB");
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter your id:");
			int id = sc.nextInt(); sc.nextLine();
			
			System.out.println("Enter your name:");
			String name = sc.nextLine();
			
			System.out.println("Enter your age:");
			int age = sc.nextInt(); sc.nextLine();
			
			System.out.println("Enter your city:");
			String city = sc.nextLine();
			
			pstmnt.setInt(1, id);
			pstmnt.setString(2, name);
			pstmnt.setInt(3, age);
			pstmnt.setString(4, city);
			
			int rowAffected = pstmnt.executeUpdate();
		
			if(rowAffected == 0) {
				System.out.println("Unable to insert the data");
			}
			else {
				System.out.println("Data inserted successfully");
			}
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				JdbcUtil.closeConnection(connect, pstmnt);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

}
