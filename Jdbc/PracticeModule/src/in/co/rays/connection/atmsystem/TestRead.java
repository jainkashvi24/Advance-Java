package in.co.rays.connection.atmsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestRead {
	public static void main(String[] args)throws Exception {
		//Load Driver
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Make Connection
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
		
		//Create Statement
		Statement stmt=conn.createStatement();
		
		//ExecuteQuery
		ResultSet rs=stmt.executeQuery("Select * from atm");
		while(rs.next()) {
			System.out.println(rs.getInt("atmId")+" " + rs.getString("location")+ " " +rs.getString("bankName")+" "+rs.getDouble("cashAvailable")+" "+rs.getString("status"));
		}
		
	}

}
