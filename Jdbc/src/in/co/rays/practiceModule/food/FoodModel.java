package in.co.rays.practiceModule.food;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FoodModel {

	public void add(FoodBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);

			// PrepareStatement
			PreparedStatement pstmt = conn.prepareStatement("insert into food values(?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getFoodItem());
			pstmt.setInt(4, bean.getQuantity());
			pstmt.setDouble(5, bean.getTotalPrice());

			pstmt.executeUpdate();
			conn.commit();
			System.out.println("Record Inserted");
		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public void update(FoodBean bean) throws SQLException {
		Connection conn = null;
		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");
			conn.setAutoCommit(false);
			// Prepare Statement
			PreparedStatement pstmt = conn
					.prepareStatement("update food set name=?,foodItem=?,quantity=?,totalPrice=? where id=?");

			pstmt.setString(1, bean.getName());
			pstmt.setString(2, bean.getFoodItem());
			pstmt.setInt(3, bean.getQuantity());
			pstmt.setDouble(4, bean.getTotalPrice());
			pstmt.setInt(5, bean.getId());

			pstmt.executeUpdate();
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

			// Make Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql", "root", "root");

			conn.setAutoCommit(false);

			// Prepare Statement
			PreparedStatement pstmt = conn.prepareStatement("Delete * from food where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();

			conn.commit();
			System.out.println("Record Deleted");

		} catch (Exception e) {
			conn.rollback();
			e.printStackTrace();
		} finally {
			conn.close();
		}
	}

	public FoodBean findByPk(int id) throws SQLException {

		Connection conn = null;
		FoodBean bean = null;

		try {
			//Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Make Connection
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/practiceModuleSql","root","root");
			
			//Prepare Statement
			PreparedStatement pstmt=conn.prepareStatement("Select * from food where id=?");
			pstmt.setInt(1, id);
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				bean=new FoodBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setFoodItem(rs.getString("foodItem"));
				bean.setQuantity(rs.getInt("quantity"));
				bean.setTotalPrice(rs.getDouble("totalPrice"));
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
