package in.co.rays.connection.mobile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestSearch {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery("Select * from mobile");
		while (rs.next()) {
			System.out.println(rs.getInt("mobileId") + " " + rs.getString("brand") + " " + rs.getString("model") + " "
					+ rs.getInt("battery") + " " + rs.getString("operatingSystem"));
		}
	}

}
