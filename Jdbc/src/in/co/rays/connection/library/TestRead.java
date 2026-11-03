package in.co.rays.connection.library;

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
	
	ResultSet rs=stmt.executeQuery("Select * from book");
	while(rs.next()) {
		System.out.println(rs.getInt("bookId")+" "+rs.getString("title")+" "+rs.getString("author")+" "+rs.getDouble("price")+" "+rs.getBoolean("availability"));
	}

}
}