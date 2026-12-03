package in.co.rays.connection.atmsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
	
	public static void main(String[] args)throws Exception {
		//Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Make Connection
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");

		//Create Statement
		Statement stmt=conn.createStatement();
		
		//ExecuteUpdate
		int i=stmt.executeUpdate("delete from atm where atmId=5");
		System.out.println(i+ " rows affected ");
	}

}
