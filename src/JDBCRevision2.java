import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCRevision2 {
	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/college";
		String username = "jdbcuser";
		String password = "JDBC_Practice_2026!";
		
		String sql = "SELECT * FROM students WHERE id = ?";
		
		try(Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement ps = con.prepareStatement(sql))
			{	
			ps.setInt(1, 102);
			
				ResultSet rs = ps.executeQuery();
				
				
				System.out.println("Database found successfully.");
				System.out.println();
				
				//boolean found = false;
				
				if(rs.next()) {
					//found = true;
					
					System.out.println("ID     : "+ rs.getInt("id"));
					System.out.println("Name   : "+ rs.getString("name"));
					System.out.println("Age    : "+ rs.getInt("age"));
					System.out.println("Course : "+ rs.getString("course"));
					System.out.println("Mark   : "+ rs.getInt("marks"));
					System.out.println("-----------------------------");
					System.out.println();
				}else{
					System.out.println("Student not found.");
				}
				
			}catch(SQLException e) {
				System.out.println("Database Error!");
				e.printStackTrace();
			}
				
	}

}
