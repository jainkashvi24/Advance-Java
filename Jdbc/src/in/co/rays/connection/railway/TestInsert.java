package in.co.rays.connection.railway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

		// Print Database
		System.out.println("Connection established: " + conn.getCatalog());

		// Create Statement
		Statement stmt = conn.createStatement();

		// ExecuteUpdate
		int i = stmt.executeUpdate(
				"insert into reservation values(101,'Kashvi',12390,20,'02-11-2026'),(102,'Mamta',12391,19,'04-11-2026'),(103,'Aakash',12345,01,'09-11-2026'),(104,'Surbhi',12365,45,'10-11-2026'),(105,'Neha',19803,24,'24-11-2026')");

		System.out.println(i + " rows affected");
	}

}
