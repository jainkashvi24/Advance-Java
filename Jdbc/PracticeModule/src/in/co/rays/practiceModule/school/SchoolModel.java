package in.co.rays.practiceModule.school;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SchoolModel {

	public void add(SchoolBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
			conn.setAutoCommit(false);

			// prepared Statement
			PreparedStatement ps = conn.prepareStatement("insert into school values(?,?,?,?,?)");
			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getName());
			ps.setString(3, bean.getAddress());
			ps.setInt(4, bean.getTotalStudent());
			ps.setString(5, bean.getPrincipal());

			ps.executeUpdate();
			System.out.println("Record Inserted");
			conn.commit();
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();

		} finally {
			conn.close();
		}
	}

	public void update(SchoolBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn
					.prepareStatement("update school set name=?,address=?,totalStudent=?,principal=? where id=?");
			ps.setString(1, bean.getName());
			ps.setString(2, bean.getAddress());
			ps.setInt(3, bean.getTotalStudent());
			ps.setString(4, bean.getPrincipal());
			ps.setInt(5, bean.getId());

			ps.executeUpdate();
			System.out.println("Record Updated");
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
			// Make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// PreparedStatement
			PreparedStatement ps = conn.prepareStatement("Delete from school where id=?");
			ps.setInt(1, id);

			ps.executeUpdate();

			System.out.println("Record Deleted");
			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public SchoolBean findByPk(int id) throws SQLException {
		Connection conn = null;
		SchoolBean bean = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Select * from school where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new SchoolBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setAddress(rs.getString("address"));
				bean.setTotalStudent(rs.getInt("totalStudent"));
				bean.setPrincipal(rs.getString("principal"));
			}
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();

		} finally {
			conn.close();
		}
		return bean;
	}

}
