package in.co.rays.practiceModule.online;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OnlineModel {

	public void insert(OnlineBean bean) throws SQLException {
		Connection conn = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);
			// Prepare Statement
			PreparedStatement pstmt = conn.prepareStatement("insert into online values(?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getName());
			pstmt.setDouble(3, bean.getPrice());
			pstmt.setString(4, bean.getCategory());
			pstmt.setInt(5, bean.getStock());

			pstmt.executeUpdate();
			System.out.println("Record Inserted Succesfully");
			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}

	}

	public void update(OnlineBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);
			// prepare statement
			PreparedStatement pstmt = conn
					.prepareStatement("update online set name=?,price=?,category=?,stock=? where id=?");

			pstmt.setString(1, bean.getName());
			pstmt.setDouble(2, bean.getPrice());
			pstmt.setString(3, bean.getCategory());
			pstmt.setInt(4, bean.getStock());
			pstmt.setInt(5, bean.getId());

			pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record Update Successfully");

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
			// prepare statement
			PreparedStatement pstmt = conn.prepareStatement("Delete * from online where id=?");

			pstmt.setInt(1, id);
			pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record Delete Successfully");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public OnlineBean findByPk(int id) throws SQLException {
		Connection conn = null;
		OnlineBean bean = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepare Statement
			PreparedStatement pstmt = conn.prepareStatement("Select * from online where id=?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new OnlineBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setPrice(rs.getDouble("price"));
				bean.setCategory(rs.getString("category"));
				bean.setStock(rs.getInt("stock"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
