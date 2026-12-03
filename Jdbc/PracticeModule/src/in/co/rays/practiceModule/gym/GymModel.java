package in.co.rays.practiceModule.gym;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GymModel {

	public void add(GymBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// prepare statement
			PreparedStatement ps = conn.prepareStatement("insert into gym values(?,?,?,?,?)");
			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getName());
			ps.setInt(3, bean.getAge());
			ps.setString(4, bean.getMembership());
			ps.setDouble(5, bean.getFee());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Inserted");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(GymBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare Statement

			PreparedStatement ps = conn.prepareStatement("update gym set name=?,age=?,membership=?,fee=? where id=?");
			ps.setInt(5, bean.getId());
			ps.setString(1, bean.getName());
			ps.setInt(2, bean.getAge());
			ps.setString(3, bean.getMembership());
			ps.setDouble(4, bean.getFee());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Update");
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
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare statement
			PreparedStatement ps = conn.prepareStatement("delete * from gym where id=?");
			ps.setInt(1, id);

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Delete");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public GymBean findByPk(int id) throws SQLException {
		Connection conn = null;
		GymBean bean = null;
		try {
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			// prepare statement
			PreparedStatement ps = conn.prepareStatement("Select * from gym where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new GymBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setAge(rs.getInt("age"));
				bean.setMembership(rs.getString("membership"));
				bean.setFee(rs.getDouble("fee"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
