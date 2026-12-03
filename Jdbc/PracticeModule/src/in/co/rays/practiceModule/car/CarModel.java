package in.co.rays.practiceModule.car;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarModel {

	public void add(CarBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);
			// prepare statement
			PreparedStatement ps = conn.prepareStatement("insert into car values(?,?,?,?,?)");
			ps.setInt(1, bean.getId());
			ps.setString(2, bean.getCarModal());
			ps.setString(3, bean.getCustomerName());
			ps.setDouble(4, bean.getRentPerDay());
			ps.setInt(5, bean.getDays());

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

	public void update(CarBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepare Statement
			PreparedStatement ps = conn
					.prepareStatement("update car set carModal=?,customerName=?,rentperDay=?,days=? where id=?");

			ps.setString(1, bean.getCarModal());
			ps.setString(2, bean.getCustomerName());
			ps.setDouble(3, bean.getRentPerDay());
			ps.setInt(4, bean.getDays());
			ps.setInt(5, bean.getId());

			ps.executeUpdate();

			conn.commit();
			System.out.println("Record Updated ");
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
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306:/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Delete from car where id=?");
			ps.setInt(1, id);

			conn.commit();
			System.out.println("Recored Deleted");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public CarBean findByPk(int id) throws SQLException {
		Connection conn = null;
		CarBean bean = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			// Prepared Statement
			PreparedStatement ps = conn.prepareStatement("Select * from car where id=?");
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				bean = new CarBean();
				bean.setId(rs.getInt("id"));
				bean.setCarModal(rs.getString("carModal"));
				bean.setCustomerName(rs.getString("customerName"));
				bean.setRentPerDay(rs.getDouble("rentPerDay"));
				bean.setDays(rs.getInt("days"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

}
