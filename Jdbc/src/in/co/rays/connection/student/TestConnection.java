package in.co.rays.connection.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
     public static void main(String[] args) throws Exception {
		 // Test the database connection here
    	 //Load Driver
    	 Class.forName("com.mysql.cj.jdbc.Driver");
    	 
    	 //Make Connection
    	 Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/advance","root","root");
    	 
    	 //Print Database Name
    	 System.out.println("Database Name: "+conn.getCatalog());
    	 
    	 //Create Statement
    	 Statement stmt=conn.createStatement();
    	 
    	 ResultSet rs=stmt.executeQuery("select * from student");
    	 
    	 while(rs.next()) {
    		 System.out.println(rs.getInt("id")+" "+rs.getString("f_name")+" "+rs.getString("l_name")+" "+rs.getInt("roll_no"));
    	 }
	 }
}
