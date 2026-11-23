package in.co.rays.practiceModule.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserModel {

	public int add(UserBean bean) throws SQLException {
		Connection conn = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModule", "root", "root");
			conn.setAutoCommit(false);

			// PreparedStatement
			PreparedStatement ps = conn.prepareStatement("insert into user values(?,?,?,?,?,?)");

			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getFirstName());
			ps.setString(3, bean.getLastName());
			ps.setString(4, bean.getLogin());
			ps.setString(5, bean.getPassword());
			ps.setDate(6, new java.sql.Date(bean.getDob().getTime()));

			ps.executeUpdate();
			conn.commit();

			System.out.println("Recored Inserted");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean.getId();
	}

	public void delete(int id) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// PreparedStatement
			PreparedStatement ps = conn.prepareStatement("Delete from user where id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(UserBean bean) throws SQLException {
		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			PreparedStatement ps = conn
					.prepareStatement("update user set firstName=?,LastName=?,Login=?,Password=?,DOB=? where id=?");
			ps.setString(1, bean.getFirstName());
			ps.setString(2, bean.getLastName());
			ps.setString(3, bean.getLogin());
			ps.setString(4, bean.getPassword());
			ps.setDate(5, new java.sql.Date(bean.getDob().getTime()));

			ps.setInt(6, bean.getId());
			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Updated");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public UserBean findByLogin(String login) throws SQLException {
		Connection conn = null;
		UserBean bean = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

	public UserBean findByPk(int id) throws SQLException {
		Connection conn = null;
		UserBean bean = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModule", "root", "root");
			PreparedStatement ps = conn.prepareStatement("Select * from user where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstName"));
                bean.setLastName(rs.getString("lastName"));
                bean.setLogin(rs.getString("login"));
                bean.setPassword(rs.getString("password"));
                bean.setDob(rs.getDate("dob"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

	public UserBean authenticate(String login, String password) throws SQLException {
		UserBean bean = findByLogin(login);
		if (bean != null && bean.getPassword().equals(password)) {
			return bean;
		}
		return null;
	}
	
	

}
