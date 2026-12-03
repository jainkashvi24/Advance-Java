package in.co.rays.connection.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance", "root", "root");

		// Print DatabaseName
		System.out.println("Connection Established:" + conn.getCatalog());

		// Create Statement
		Statement stmt = conn.createStatement();
		
		//Execute Update
		int i = stmt.executeUpdate("insert into student values(6,'Mamta','Jain',16)");
		System.out.println(i + " rows affected");

	}

}
