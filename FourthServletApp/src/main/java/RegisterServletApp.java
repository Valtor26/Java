
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Register")
public class RegisterServletApp extends HttpServlet {
	
	public RegisterServletApp() {
		System.out.println("Servlet obj is created internally by container");
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("uname");
		String city = request.getParameter("ucity");
		
		System.out.println("Name " +name+ " City " +city);
//		PrintWriter writer = response.getWriter();
		
//		writer.println("Hello " + name);
//		writer.println("I know you're from " + city);
		
		response.sendRedirect("/FourthServletApp/success.jsp");
		
//		writer.println("<html> <head> <title> Second Web App </title></head>");
//		writer.println("<body bgcolor='cyan'> <h1><marquee> Welcome to our dynamic app </marquee></h1>");
//		writer.println("<table>");
//		writer.println("<tr> <th>Name</th> <th>CITY</th> </tr>");
//		writer.println("<tr><td> "+name+"</td> <td> " +city+ "</td> </td>");
//		
//		writer.println("</table></body>");
//		
//		writer.println("</html>");
//		
//		writer.close();
	}

}
