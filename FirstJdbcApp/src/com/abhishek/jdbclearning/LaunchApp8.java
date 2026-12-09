package com.abhishek.jdbclearning;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class LaunchApp8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection connect = null;
		PreparedStatement pstmnt = null;
		
		try {
			connect = JdbcUtil.getConnection();
			
			String sql = "Delete from studentinfo where id=?";
			pstmnt = connect.prepareStatement(sql);
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the required data to delete the record");
			System.out.println("Enter the id: ");
			int id = sc.nextInt(); sc.nextLine();
			
			pstmnt.setInt(1, id);
			
			int rowAffected = pstmnt.executeUpdate();
			
			if(rowAffected == 0) {
				System.out.println("Unable to delete the record");
			} else {
				System.out.println("Record deleted successfully");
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
