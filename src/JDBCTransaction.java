import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCTransaction {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/college";
		String username = "jdbcuser";
		String password = "password";
		
		String DebitSQL = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
		String CreditSQL = "UPDATE accounts SET balance = balance + ? WHERE id = ?";
		
		try(Connection con = DriverManager.getConnection(url, username, password))
		{
			con.setAutoCommit(false);
			
			try(
				PreparedStatement debit = con.prepareStatement(DebitSQL);
				PreparedStatement credit = con.prepareStatement(CreditSQL)
				)	{
					debit.setInt(1, 1000);
					debit.setInt(2, 101);
					
					int debitRows = debit.executeUpdate();
					
					credit.setInt(1, 1000);
					credit.setInt(2, 102);
					
					int creditRows = credit.executeUpdate();
					
					if(debitRows == 1 && creditRows == 1) {
						
						con.commit();
						System.out.println("Transaction Successful!");
						System.out.println("Money Transferred Successfully.	");
						
					}else {
						
						con.rollback();
						System.out.println("Transaction Failed!");
						System.out.println("Changes Rolled Back.");
						
					}
					
				}catch(SQLException e) {
					con.rollback();
					throw e;
				}
			
		}catch(SQLException e) {
			System.out.println("Database Error!");
			e.printStackTrace();
		}
	}
}
