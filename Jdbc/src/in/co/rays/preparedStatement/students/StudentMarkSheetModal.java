package in.co.rays.preparedStatement.students;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMarkSheetModal {

	public void create() throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// Create PreparedStatement
			PreparedStatement pstmt = conn.prepareStatement(
					"Create table stMarks(id int primary key,roll int,name varchar(45),phy int,chem int,maths int)");
			int i = pstmt.executeUpdate();
			conn.commit();
			System.out.println("table create successfully" + i);
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void add(int id, int roll, String name, int phy, int chem, int maths) throws SQLException {

		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement pstmt = conn.prepareStatement("insert into stMarks values(?,?,?,?,?,?)");

			pstmt.setInt(1, id);
			pstmt.setInt(2, roll);
			pstmt.setString(3, name);
			pstmt.setInt(4, phy);
			pstmt.setInt(5, chem);
			pstmt.setInt(6, maths);

			pstmt.executeUpdate();

			conn.commit();
			System.out.println("Record Inserted Successfully");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(int id, int roll, String name, int phy, int chem, int maths) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Create PreparedStatement

			PreparedStatement pstmt = conn
					.prepareStatement("update stMarks set roll=?,name=?,phy=?,chem=?,maths=? where id=?");
			pstmt.setInt(1, roll);
			pstmt.setString(2, name);
			pstmt.setInt(3, phy);
			pstmt.setInt(4, chem);
			pstmt.setInt(5, maths);
			pstmt.setInt(6, id);

			pstmt.executeUpdate();
			System.out.println("Update Successfully");

			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void read() throws SQLException {
		Connection conn = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare Statement
			PreparedStatement pstmt = conn.prepareStatement("Select * from stMarks");

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " " + rs.getInt("roll") + " " + rs.getString("name") + " "
						+ rs.getInt("phy") + " " + rs.getInt("chem") + " " + rs.getInt("maths"));
			}

			conn.commit();
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void delete(int id) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// PrepareStatement
			PreparedStatement pstmt = conn.prepareStatement("Delete from stMarks where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();
			System.out.println("Delete Successfully");
			conn.commit();
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

}
