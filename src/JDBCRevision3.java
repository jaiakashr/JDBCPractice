import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCRevision3 {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/college";
		String username = "jdbcuser";
		String password = "JDBC_Practice_2026!";
		
		String sql = "INSERT INTO students(name, age, marks, course, emails) VALUES (?, ?, ?, ?, ?)";
		
		try(Connection con = DriverManager.getConnection(url, username, password);
			PreparedStatement ps = con.prepareStatement(sql);
			Scanner scan = new Scanner(System.in))
		{
			
			System.out.println("Database connected successfully.");
			System.out.println();
			
			System.out.println("Enter Name : ");
			String name = scan.nextLine();
			
			System.out.println("Enter Age : ");
			int age = scan.nextInt();
			scan.nextLine();
			
			System.out.println("Enter Marks ; ");
			int marks = scan.nextInt();
			scan.nextLine();
			
			System.out.println("Enter Course : ");
			String course = scan.nextLine();
			
			System.out.println("Enter Email : ");
			String emails = scan.nextLine();
			
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setInt(3, marks);
			ps.setString(4, course);
			ps.setString(5, emails);
			
			int rows = ps.executeUpdate();
			
			if(rows>0) {
				System.out.println("Student Updated! ");
				System.out.println();
				
				String sql2 = "SELECT * FROM students";
				
				try(PreparedStatement ps1 = con.prepareStatement(sql2);
					ResultSet rs = ps1.executeQuery())
				{
					System.out.println("--------- Updated student Table --------");
					
					while(rs.next()) {
						System.out.println("ID     : " + rs.getInt("id"));
				        System.out.println("Name   : " + rs.getString("name"));
				        System.out.println("Age    : " + rs.getInt("age"));
				        System.out.println("Course : " + rs.getString("course"));
				        System.out.println("Marks  : " + rs.getInt("marks"));

				        System.out.println("-----------------------------");
					}
					
				}
				
			}else {
				System.out.println("Student Insertion failed.");
			}
			
		}catch(SQLException e) {
			System.out.println("Database Error");
			e.printStackTrace();
		}
		
	}

}
