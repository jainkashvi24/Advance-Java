package in.co.rays.connection.mobile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdate {

	public static void main(String[] args) throws SQLException {
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
			
			conn.setAutoCommit(false);
			Statement stmt=conn.createStatement();
			
			int i= stmt.executeUpdate("update mobile set brand='vivo' where mobileId=1");
			conn.commit();
			System.out.println(i);

		} catch (Exception e) {
            conn.rollback();
            e.printStackTrace();
		}
		
		finally {
			conn.close();
		}
	}

}
