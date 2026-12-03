package in.co.rays.practiceModule.railway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RailwayModel {

	public void add(RailwayBean bean) throws SQLException {

		Connection conn = null;
		try {

			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemodulesql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("insert into railway values(?,?,?,?,?)");
			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getName());
			ps.setInt(3, bean.getTrainNo());
			ps.setInt(4, bean.getSeatNo());
			ps.setString(5, bean.getJourneyDate());

			ps.executeUpdate();
			conn.commit();
			System.out.println("Recored Inserted");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}

	}

	public void update(RailwayBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn
					.prepareStatement("update railway set name=?,trainNo=?,seatNo=?,journeyDate=? where id=?");
			ps.setInt(1,bean.getId());
			ps.setInt(1,bean.getId());
			ps.setInt(1,bean.getId());
			ps.setInt(1,bean.getId());
			ps.setInt(1,bean.getId());
			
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
			// make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306:/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// prepared statement
			PreparedStatement ps = conn.prepareStatement("Delete from railway where id=?");
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Delete Recorded");
			conn.commit();

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();

		}
	}

	public RailwayBean findByPk(int id) throws SQLException {

		Connection conn = null;
		RailwayBean bean = null;

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Select * from railway");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				bean = new RailwayBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setTrainNo(rs.getInt("trainNo"));
				bean.setSeatNo(rs.getInt("seatNo"));
				bean.setJourneyDate(rs.getString("journeyDate"));
			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			conn.close();
		}
		return bean;
	}

}
