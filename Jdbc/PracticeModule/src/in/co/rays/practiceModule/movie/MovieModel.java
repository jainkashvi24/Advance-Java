package in.co.rays.practiceModule.movie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MovieModel {

	public int nextPk() throws SQLException {
		Connection conn = null;
		int pk = 0;
		try {
			// Driver load
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemodulesql", "root", "root");

			// prepared statement
			PreparedStatement ps = conn.prepareStatement("Select max(id) from movie");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				pk = rs.getInt(1);
			}
			pk = pk + 1;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return pk;
	}

	public void add(MovieBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Driver load
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemodulesql", "root", "root");
			conn.setAutoCommit(false);

			// prepared statement
			PreparedStatement ps = conn.prepareStatement("insert into movie values (?,?,?,?,?)");
			ps.setInt(1, nextPk());
			ps.setString(2, bean.getName());
			ps.setString(3, bean.getSeatNo());
			ps.setString(4, bean.getShowTime());
			ps.setDouble(5, bean.getPrice());

			ps.executeUpdate();
			System.out.println("Recored Inserted");
			conn.commit();
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(MovieBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// PreparedStatement
			PreparedStatement ps = conn
					.prepareStatement("update movie set name=?,seatNo=?,showTime=?,price=? where id=?");
			ps.setString(1, bean.getName());
			ps.setString(2, bean.getSeatNo());
			ps.setString(3, bean.getShowTime());
			ps.setDouble(4, bean.getPrice());
			ps.setInt(5, bean.getId());
			ps.executeUpdate();
			System.out.println("Recored Updated");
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

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Delete from movie where id=?");
			ps.setInt(1, id);

			ps.executeUpdate();
			System.out.println("Recored deleted");
			conn.commit();
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public MovieBean findByPk(int id) throws SQLException {
		Connection conn = null;
		MovieBean bean = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// PreparedStatement
			PreparedStatement ps = conn.prepareStatement("Select * from movie where id=?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new MovieBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setSeatNo(rs.getString("seatNo"));
				bean.setShowTime(rs.getString("showTime"));
				bean.setPrice(rs.getDouble("price"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
