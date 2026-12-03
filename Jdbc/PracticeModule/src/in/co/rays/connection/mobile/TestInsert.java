package in.co.rays.connection.mobile;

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

			// Create Statement
			Statement stmt = conn.createStatement();

			conn.setAutoCommit(false);

			int i = stmt.executeUpdate("insert into mobile values(1,'mi','note 10',2000,'android')");
			conn.commit();
			System.out.println(i + "rows affected");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}
}
