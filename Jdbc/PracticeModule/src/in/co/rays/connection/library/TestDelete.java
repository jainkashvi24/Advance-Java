package in.co.rays.connection.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDelete {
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

			int i = stmt.executeUpdate("Delete from book where bookId=4");
			conn.commit();
			System.out.println(i + " rows affected");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

}
