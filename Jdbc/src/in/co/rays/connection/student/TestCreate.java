package in.co.rays.connection.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestCreate {

	public static void main(String[] args) throws Exception {

		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advance", "root", "root");

		System.out.println("Connection Established : " + conn.getCatalog());

		// Create Statement
		Statement stmt = conn.createStatement();

		// ExecuteUpdate

		int i = stmt.executeUpdate("Create table student(id int primary key,f_name varchar(10),l_name varchar(10),roll_no int)");
		System.out.println(i + "rows affected");

	}
}
