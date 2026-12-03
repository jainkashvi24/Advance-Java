package in.co.rays.connection.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {

	public static void main(String[] args) throws Exception {
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance", "root", "root");

		System.out.println("Connection established: " + conn.getCatalog());
		
		//Create Statement
		Statement stmt=conn.createStatement();
		
		//ExecuteUpdate
		int i=stmt.executeUpdate("Delete from student where id=6");
		System.out.println(i+" rows affected");
	}

}
