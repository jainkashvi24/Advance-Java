package in.co.rays.connection.atmsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;


public class TestCreate {

	public static void main(String[] args)throws Exception {
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Table name: ");
		String name=scan.next();
		//Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Create Connection
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
		
		//Create Statement
		Statement stmt=conn.createStatement();
		
		//ExecuteUpdate
		int i=stmt.executeUpdate("Create table if not exists "+name+"(atmId int primary key,location varchar(45),bankName varchar(45),cashAvailable double,status varchar(45))");
		
		System.out.println(i + " rows affected");
		
		scan.close();
		
	}
}
