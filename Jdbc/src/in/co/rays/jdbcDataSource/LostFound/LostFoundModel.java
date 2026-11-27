package in.co.rays.jdbcDataSource.LostFound;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.co.rays.util.JDBCDataSource;

public class LostFoundModel {
	public void add(LostBean bean) {
		Connection conn = null;
		LostBean existBean = findByContact(bean.getContact());

		if (existBean != null) {
			throw new RuntimeException("login already exist");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("Insert into lost valuse(?,?,?,?,?)");
			pstmt.setInt(1, nextPk());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getColor());
			pstmt.setString(4, bean.getLocation());
			pstmt.setString(5, bean.getContact());

			pstmt.executeUpdate();
			System.out.println("Record Inserted");
			conn.commit();
		} catch (Exception e) {
			JDBCDataSource.trnRollBack(conn);
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

	}

	public int nextPk() {
		Connection conn = null;
		int pk = 0;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Select max(id) from lost");
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				pk = rs.getInt(1);
			}
			pk = pk + 1;
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk;
	}

	public LostBean findByContact(String contact) {
		Connection conn = null;
		LostBean bean = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select * from lost where contact=?");
			pstmt.setString(1, contact);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new LostBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setColor(rs.getString("color"));
				bean.setLocation(rs.getString("location"));
				bean.setContact(rs.getString("contact"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	return bean;

	}

	public void update(LostBean bean) {
		Connection conn = null;
		LostBean existBean = findByContact(bean.getContact());

		if (existBean != null)
			try {

				conn = JDBCDataSource.getConnection();
				conn.setAutoCommit(false);

				PreparedStatement pstmt = conn
						.prepareStatement("update lost set name=?,color=?,location=?,contact=? where id=?");
				pstmt.setString(1, bean.getName());
				pstmt.setString(2, bean.getColor());
				pstmt.setString(3, bean.getLocation());
				pstmt.setString(4, bean.getContact());
				pstmt.setInt(5, bean.getId());
			} catch (Exception e) {
				e.printStackTrace();
				JDBCDataSource.trnRollBack(conn);
			} finally {
				JDBCDataSource.closeConnection(conn);
			}
	}

	public void delete() {
	}

	public LostBean findByPk(int id) {
		LostBean bean = null;
		return bean;
	}

	public LostBean search() {
		LostBean bean = null;

		return bean;
	}

}
