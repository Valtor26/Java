package com.abhishek.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class LaunchApp7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection connect = null;
		PreparedStatement pstmnt = null;
		
		try {
			connect = JdbcUtil.getConnection();
			
			String sql = "UPDATE studentinfo set sage=? WHERE id=?";
			pstmnt = connect.prepareStatement(sql);
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Please enter info that needs to be updated");
			System.out.println("Enter your id: ");
			int id = sc.nextInt(); sc.nextLine();
			System.out.println("Enter your age to be updated:");
			int age = sc.nextInt(); sc.nextLine();
			
			pstmnt.setInt(1, age);
			pstmnt.setInt(2, id);
			
			int rowsAffected = pstmnt.executeUpdate();
			
			if(rowsAffected == 0) {
				System.out.println("Unable to update the data");
			} else {
				System.out.println("Data updated successfully");
			}
			
		} 
		catch (SQLException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		finally {
			try {
				JdbcUtil.closeConnection(connect, pstmnt);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
