package in.co.rays.connection.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsert {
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

			int i = stmt.executeUpdate(
					"insert into book values(101, 'The Great Gatsby', 'F. Scott Fitzgerald', 10.99, TRUE),\r\n"
							+ "(102, 'To Kill a Mockingbird', 'Harper Lee', 12.50, TRUE),\r\n"
							+ "(103, '1984', 'George Orwell', 8.99, FALSE),\r\n"
							+ "(104, 'Pride and Prejudice', 'Jane Austen', 9.99, TRUE),\r\n"
							+ "(105, 'The Catcher in the Rye', 'J.D. Salinger', 11.25, FALSE)");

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
