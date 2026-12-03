package in.co.rays.connection.atmsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {
		

		
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
		
		//Create Statement
		Statement stmt=conn.createStatement();
		
		
		//ExecuteUpdate
		int i=stmt.executeUpdate("insert into atm values(1,'indore','sbi',2000000,'open'),(2,'bhopal','hdfc',1000000,'close'),(3,'pune','axis',500000,'open'),(4,'mumbai','indian',3000000,'open'),(5,'banglore','kotak',100000,'close')");
        System.out.println( i + " rows affected");
	}
}
