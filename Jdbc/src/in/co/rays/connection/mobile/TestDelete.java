package in.co.rays.connection.mobile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
	public static void main(String[] args)throws Exception {
		Connection conn=null;
		try {
		//Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Make Connection
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
			
			//Create Statement
			Statement stmt=conn.createStatement();
			conn.setAutoCommit(false);
			int i= stmt.executeUpdate("Delete from mobile where mobileId=1");
			
			conn.commit();
			System.out.println(i);
		}
		catch(Exception e) {
			conn.rollback();
			e.printStackTrace();
			
		}
	}

}
