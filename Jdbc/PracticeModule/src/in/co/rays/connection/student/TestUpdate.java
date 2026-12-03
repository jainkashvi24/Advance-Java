package in.co.rays.connection.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {

	public static void main(String[] args) throws Exception {

		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance", "root", "root");

		// Print Database Name
		System.out.println("Connection established: " + conn.getCatalog());

		// Create Statement
		Statement stmt = conn.createStatement();

		// Execute Update
		int i = stmt.executeUpdate("update student set f_name='Varsha' where id=3");
		System.out.println(i + " rows affected");

	}
}
