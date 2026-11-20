package in.co.rays.practiceModule.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HotelModel {

	public void add(HotelBean bean) throws SQLException {
		Connection conn = null;
		try {
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practicemoduleSql", "root", "root");
			conn.setAutoCommit(false);
			// prepare statement
			PreparedStatement ps = conn.prepareStatement("insert into hotel values(?,?,?,?,?)");
			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getName());
			ps.setString(3, bean.getAddress());
			ps.setInt(4, bean.getRoomCount());
			ps.setDouble(5, bean.getRating());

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

	public void update(HotelBean bean) throws SQLException {
		Connection conn = null;
		try {
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql");
			conn.setAutoCommit(false);
			// prepare statement
			PreparedStatement ps = conn
					.prepareStatement("update hotel set name=?,address=?,roomCount=?,rating=? where id=?");
			ps.setInt(5, bean.getId());
			ps.setString(1, bean.getName());
			ps.setString(2, bean.getAddress());
			ps.setInt(3, bean.getRoomCount());
			ps.setDouble(4, bean.getRating());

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

	public void delete(int id) throws SQLException {
		Connection conn = null;
		try {
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);
			// prepare statement
			PreparedStatement ps = conn.prepareStatement("Delete * from hotel where id=?");
			ps.setInt(1, id);

			ps.executeUpdate();
			conn.commit();
			System.out.println("Record Deleted");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public HotelBean findByPk(int id) throws SQLException {
		Connection conn = null;
		HotelBean bean = null;
		try {
			// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// make connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// prepare statement
			PreparedStatement ps = conn.prepareStatement("Select * from hotel where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new HotelBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setAddress(rs.getString("address"));
				bean.setRoomCount(rs.getInt("roomCount"));
				bean.setRating(rs.getDouble("rating"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
