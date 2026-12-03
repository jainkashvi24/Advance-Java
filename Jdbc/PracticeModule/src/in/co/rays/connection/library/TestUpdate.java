package in.co.rays.connection.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdate {
	public static void main(String[] args)throws SQLException {
		Connection conn=null;
		try {
			//Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Make Connection
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
			
			conn.setAutoCommit(false);
			
			//Create Statement
			Statement stmt=conn.createStatement();
			
			int i=stmt.executeUpdate("update book set price=3000.00 where bookId=101");
			conn.commit();
			System.out.println(i + " rows affected");
		}catch(Exception e) {
			conn.rollback();
			e.printStackTrace();
		}
		finally {
			conn.close();
		}
	}

}
