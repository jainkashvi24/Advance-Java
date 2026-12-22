package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.rays.bean.LostBean;
import com.rays.util.JDBCDataSource;

public class LostModel {

	public int add(LostBean bean) {
		Connection conn = null;
		LostBean existBean = findByName(bean.getName());

		if (existBean != null) {
			throw new RuntimeException("Item already added in queue");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("Insert into lost values(?,?,?,?,?)");
			pstmt.setInt(1, nextPk());
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getColor());
			pstmt.setString(4, bean.getLocation());
			pstmt.setString(4, bean.getContact());

			int i = pstmt.executeUpdate();
			System.out.println(i + " rows affected");

			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean.getId();
	}

	public void update(LostBean bean) {
		Connection conn = null;
		LostBean existBean = findByName(bean.getName());

		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new RuntimeException("Item already added in queue");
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

			System.out.println("Update Succesfully");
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
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Delete from lost where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();
			System.out.println("Recored Deleted");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int nextPk() {
		int pk = 0;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select max(id) as id from lost");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt("id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;

	}

	public LostBean findByName(String Name) {
		Connection conn = null;
		LostBean bean = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select * from lost where name=?");
			pstmt.setString(1, bean.getName());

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

}
