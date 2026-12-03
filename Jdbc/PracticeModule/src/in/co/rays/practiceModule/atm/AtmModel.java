package in.co.rays.practiceModule.atm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AtmModel {

	public void add(AtmBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemodulesql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("insert into atm values(?,?,?,?,?)");

			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getLocation());
			ps.setString(3, bean.getBankName());
			ps.setDouble(4, bean.getCashAvailable());
			ps.setString(5, bean.getStatus());
			ps.executeUpdate();

			conn.commit();
			System.out.println("Recored Inserted");
		} catch (Exception e) {
			conn.close();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(AtmBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// prepared statement
			PreparedStatement ps = conn
					.prepareStatement("update atm set location=?,bankName=?,cashAvailable=?,status=? where id=?");
			ps.setString(1, bean.getLocation());
			ps.setString(2, bean.getBankName());
			ps.setDouble(3, bean.getCashAvailable());
			ps.setString(4, bean.getStatus());
			ps.setInt(5, bean.getId());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Recored Updated");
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
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemodulesql", "root", "root");
			conn.setAutoCommit(false);

			// prepared statement
			PreparedStatement ps = conn.prepareStatement("Delete from atm where id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
			conn.commit();
			System.out.println("Recored Deleted");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public AtmBean findByPk(int id) throws SQLException {
		Connection conn = null;
		AtmBean bean = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Select * from atm where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				bean = new AtmBean();
				bean.setId(rs.getInt("id"));
				bean.setLocation(rs.getString("location"));
				bean.setBankName(rs.getString("bankName"));
				bean.setCashAvailable(rs.getDouble("cashAvailable"));
				bean.setStatus(rs.getString("status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
