package in.co.rays.connection.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestCreate {
	public static void main(String[] args) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// Create Statement
			Statement stmt = conn.createStatement();

			// ExecuteUpdate
			int i = stmt.executeUpdate(
					"Create table if not exists book(bookId int primary key,title varchar(45),author varchar(45),price double,availability boolean )");

			conn.commit();
			System.out.println(i + " rows affected");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		}
		finally {
			conn.close();
		}
	}

}
