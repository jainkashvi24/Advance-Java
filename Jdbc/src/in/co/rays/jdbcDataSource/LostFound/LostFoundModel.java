package in.co.rays.jdbcDataSource.LostFound;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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
			PreparedStatement pstmt = conn.prepareStatement("Insert into lost values(?,?,?,?,?)");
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
			PreparedStatement pstmt = conn.prepareStatement("Select * from lost where contact = ?");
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

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;

	}

	public void update(LostBean bean) {
		Connection conn = null;
		LostBean existBean = findByContact(bean.getContact());

		if (existBean != null && existBean.getId() != bean.getId()) {
			throw new RuntimeException("Record Not matched");
		}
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

			pstmt.executeUpdate();
			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public void delete(int id) {
		Connection conn = null;
		LostBean existBean = findByPk(id);

		if (existBean == null)
			throw new RuntimeException("Id not found");

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Delete from lost where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();

			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public LostBean findByPk(int id) {
		Connection conn = null;
		LostBean bean = null;
		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement("Select * from lost where id=?");
			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = new LostBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setColor(rs.getString("color"));
				bean.setLocation(rs.getString("location"));
				bean.setContact(rs.getString("contact"));
			}
			;
		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;
	}

	public List<LostBean> search(LostBean bean, int pageNo, int pageSize) {

		Connection conn = null;
		List<LostBean> list = new ArrayList<LostBean>();

		StringBuffer sql = new StringBuffer("Select * from user where 1=1");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append("and id =" + bean.getId());
			}
			if (bean.getName() != null && bean.getName().length() > 0) {
				sql.append("and name like '" + bean.getName() + "% '");
			}
		}

		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append("limit " + index + ", " + pageSize);
		}

		System.out.println("SQL ==========>" + sql.toString());

		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new LostBean();
				bean.setId(rs.getInt("id"));
				bean.setName(rs.getString("name"));
				bean.setColor(rs.getString("color"));
				bean.setLocation(rs.getString("location"));
				bean.setContact(rs.getString("contact"));
				list.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return list;
	}

}
