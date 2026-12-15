import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCException {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/college";
		String username = "jdbcuser";
		String password = "password";
		
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Database connected successfully!");
			con.close();
		}catch(SQLException e) {
			System.out.println("Database connection failed!");
			System.out.println("Error : "+ e.getMessage());
			System.out.println("Error code : "+ e.getErrorCode());
			System.out.println("SQL state : " + e.getSQLState());
		}
	}
}