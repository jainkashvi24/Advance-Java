package in.co.rays.practiceModule.user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserModel {

	public int nextPk() throws SQLException {
		Connection conn = null;
		int pk = 0;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare Statement
			PreparedStatement ps = conn.prepareStatement("Select max(id) from user");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
			}
			pk = pk + 1;

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return pk;
	}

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

			ps.setInt(1, nextPk());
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

	public List<UserBean> search(UserBean bean, int pageNo, int pageSize) throws Exception {
		Connection conn = null;
		List<UserBean> list = new ArrayList<>();
		StringBuffer sql = new StringBuffer("Select * from user where 1=1");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append("and id=" + bean.getId());
			}
			if (bean.getFirstName() != null && bean.getFirstName().length() > 0) {
				sql.append("and firstName like '" + bean.getFirstName() + "%'");
			}
			if (bean.getLastName() != null && bean.getLastName().length() > 0) {
				sql.append("and lastName like '" + bean.getLastName() + "%'");
			}
		}
		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append("limit" + index + "," + pageSize);
		}

		System.out.println("sql ========>" + sql.toString());

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModeuleSql", "root", "root");

			// PreparedStatement
			PreparedStatement ps = conn.prepareStatement(sql.toString());
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				bean = new UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstName"));
				bean.setLastName(rs.getString("lastName"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));
				list.add(bean);
			}
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return list;
	}

}
