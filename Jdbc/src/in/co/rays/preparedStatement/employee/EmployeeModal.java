package in.co.rays.preparedStatement.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class EmployeeModal {

	public void create() throws Exception {
		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

		// Prepared Statement
		PreparedStatement pstmt = conn.prepareStatement(
				"Create table employee (employeeId int primary key,name varchar(45),department varchar(45),salary double,joiningDate date)");

		pstmt.executeUpdate();

		System.out.println("Table Created");
	}

	public void add(int employeeId, String name, String department, double salary, Date joiningDate)
			throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement pstmt = conn.prepareStatement("insert into employee values(?,?,?,?,?)");
			pstmt.setInt(1, employeeId);
			pstmt.setString(2, name);
			pstmt.setString(3, department);
			pstmt.setDouble(4, salary);
			pstmt.setDate(5, new java.sql.Date(joiningDate.getTime()));

			pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record inserted");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(int employeeId, String name, String department, double salary, Date joiningDate)
			throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare statement
			PreparedStatement pstmt = conn.prepareStatement(
					"update employee set name=?,department=?,salary=?,joiningDate=? where employeeId=?");

			pstmt.setString(1, name);
			pstmt.setString(2, department);
			pstmt.setDouble(3, salary);
			pstmt.setDate(4, new java.sql.Date(joiningDate.getTime()));
			pstmt.setInt(5, employeeId);

			pstmt.executeUpdate();

			conn.commit();
			System.out.println("Record Updated");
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
			// Load Class
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
		

			// Prepare Statement
			PreparedStatement ps = conn.prepareStatement("Select * from employee");

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("employeeId") + " " + rs.getString("name") + " " + rs.getString("department") + " "
						+ rs.getDouble("salary") + " " + rs.getDate("joiningDate"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void delete(int employeeId) throws SQLException {

		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare statement
			PreparedStatement ps = conn.prepareStatement("Delete from employee where employeeId=?");
			ps.setInt(1, employeeId);

			ps.executeUpdate();

			conn.commit();

			System.out.println("Delete record Successfully");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		}
	}

}
