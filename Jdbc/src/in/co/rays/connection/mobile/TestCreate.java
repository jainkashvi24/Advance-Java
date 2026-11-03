package in.co.rays.connection.mobile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestCreate {
	
	public static void main(String[] args)throws SQLException {
		Connection conn=null;
		try {
		//Load Driver 
		Class.forName("com.mysql.cj.jdbc.Driver");
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
		//Create Statement
		Statement stmt = conn.createStatement();
		conn.setAutoCommit(false);
		int i=stmt.executeUpdate("Create table if not exists mobile(mobileId int primary key,brand varchar(45),model varchar(45),battery int,operatingSystem varchar(45))");
		
		System.out.println(i);
		conn.commit();
		}
		
		catch(Exception e) {
			conn.rollback();
			e.printStackTrace();
		}
		
	}

}
