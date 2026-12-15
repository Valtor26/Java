import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model 
{
	private String uname;
	private String email;
	private String password;
	private String city;
	
	
	public String getUname() {
		return uname;
	}
	
	public void setUname(String uname) {
		this.uname = uname;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public int register() {
		
		Connection connect = null;
		PreparedStatement pstmt = null;
		int row = 0;
		
		try {
			connect = JdbcUtil.getConnection();
			String sql = "INSERT INTO user_data VALUES(?,?,?,?)";
			pstmt = connect.prepareStatement(sql);
			
			pstmt.setString(1, uname);
			pstmt.setString(2, email);
			pstmt.setString(3, password);
			pstmt.setString(4, city);
			
			row = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		finally {
			try {
				JdbcUtil.closeResource(connect, pstmt);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return row;
	}
	
	
}
