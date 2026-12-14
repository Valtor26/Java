

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/Register")
public class Register extends HttpServlet 
{
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		System.out.println("Control in servlet");
		
		String name = request.getParameter("uname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String city = request.getParameter("ucity");
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/registrationapp";
			String user = "root";
			String pass = "root26";
			Connection connect = DriverManager.getConnection(url,user,pass);
			
			PreparedStatement pstmnt = connect.prepareStatement("INSERT INTO user_data VALUES(?,?,?,?)");
			
			pstmnt.setString(1, name);
			pstmnt.setString(2, email);
			pstmnt.setString(3, password);
			pstmnt.setString(4, city);
			
			int rowAffected = pstmnt.executeUpdate();
			
			PrintWriter pw = response.getWriter();
			
			if(rowAffected != 0) {
				pw.println("<h1>Registration Success</h1>");
			} 
			else {
				pw.println("<h1>Registration Failed</h1>");
			}
			
			pw.close();
			connect.close();
		} 
		catch (ClassNotFoundException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		
	}

}
