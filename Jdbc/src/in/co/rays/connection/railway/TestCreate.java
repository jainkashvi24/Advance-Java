package in.co.rays.connection.railway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestCreate {
	public static void main(String[] args) throws Exception {
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

		// Print DatabaseName
		System.out.println("Connection established " + conn.getCatalog());

		// Create Statement
		Statement stmt = conn.createStatement();

		// ExecuteUpdate
		int i = stmt.executeUpdate(
				"Create table if not exists reservation(bookingId int primary key,passengerName varchar(45),trainNo int,seatNo int,journeyDate varchar(45))");
		System.out.println(i + "rows affected");
	}

}
