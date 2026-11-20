package in.co.rays.practiceModule.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMarksModel {

	public int add(StudentBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// prepare Statement
			PreparedStatement ps = conn.prepareStatement("insert into stmarks values(?,?,?,?,?,?)");

			ps.setInt(1, bean.getId());
			ps.setInt(2, bean.getRoll());
			ps.setString(3, bean.getName());
			ps.setInt(4, bean.getPhy());
			ps.setInt(5, bean.getChem());
			ps.setInt(6, bean.getMaths());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record inserted Successfully");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}

		return bean.getId();
	}

	public void update(StudentBean bean) throws SQLException {

		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn
					.prepareStatement("update stmarks set roll=?,name=?,phy=?,chem=?,maths=? where id=?");
			ps.setInt(1, bean.getRoll());
			ps.setString(2, bean.getName());
			ps.setInt(3, bean.getPhy());
			ps.setInt(4, bean.getChem());
			ps.setInt(5, bean.getMaths());
			ps.setInt(6, bean.getId());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Updated Successfully");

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
			conn = DriverManager.getConnection("jdbc:mysql:localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement pstmt = conn.prepareStatement("Delete from stmarks where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();
			System.out.println("Record Deleted Sucessfully");

			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public StudentBean findByPk(int id) throws SQLException {
		Connection conn = null;
		StudentBean bean = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// PreparedStatement

			PreparedStatement pstmt = conn.prepareStatement("Select * from stmarks where id=?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = new StudentBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll(rs.getInt("roll"));
				bean.setName(rs.getString("name"));
				bean.setPhy(rs.getInt("phy"));
				bean.setChem(rs.getInt("chem"));
				bean.setMaths(rs.getInt("maths"));
				bean.setLogin(rs.getString("login"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

	public StudentBean findByLogin(String login) throws SQLException {
		Connection conn = null;
		StudentBean bean = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement pstmt = conn.prepareStatement("Select * from stmarks where login=?");

			pstmt.setString(1, login);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new StudentBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll(rs.getInt("roll"));
				bean.setName(rs.getString("name"));
				bean.setPhy(rs.getInt("phy"));
				bean.setChem(rs.getInt("chem"));
				bean.setMaths(rs.getInt("maths"));
				bean.setLogin(rs.getString("login"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;

	}

	public StudentBean findByAuthentication(String login, String password) throws SQLException {

		Connection conn = null;
		StudentBean bean = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement pstmt = conn.prepareStatement("Select * from stmarks where login=? and password=?");
			pstmt.setString(1, login);
			pstmt.setString(2, password);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = new StudentBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll(rs.getInt("roll"));
				bean.setName(rs.getString("name"));
				bean.setPhy(rs.getInt("phy"));
				bean.setChem(rs.getInt("chem"));
				bean.setMaths(rs.getInt("maths"));
				bean.setLogin(rs.getString("login"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}
	
}
