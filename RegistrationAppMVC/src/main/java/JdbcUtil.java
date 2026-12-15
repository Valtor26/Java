import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil 
{
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Driver is registered");
	}
	
	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/registrationapp";
		String user = "root";
		String password = "root26";
		 
		return DriverManager.getConnection(url, user, password);
	}
	
	public static void closeResource(Connection connect, Statement stmt) throws SQLException {
		if(connect != null) connect.close();
		if(stmt != null) stmt.close();
	}
}
