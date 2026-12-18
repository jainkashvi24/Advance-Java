package com.rays.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.rays.bean.MarksheetBean;
import com.rays.util.JDBCDataSource;

public class MarksheetModel {

	public int add(MarksheetBean bean) {
		Connection conn = null;
		
		MarksheetBean existBean = findByRoll(bean.getRoll());
		if (existBean != null) {
			throw new RuntimeException("Data already inserted");
		}
		
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("Insert into stmarks values(?,?,?,?,?,?,?)");
			pstmt.setInt(1, nextPk());
			pstmt.setInt(2, bean.getRoll());
			pstmt.setString(3, bean.getName());
			pstmt.setInt(4, bean.getPhysics());
			pstmt.setInt(5, bean.getChemistry());
			pstmt.setInt(6, bean.getMaths());
			pstmt.setString(7, bean.getLogin());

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

	public void update(MarksheetBean bean) {
		Connection conn = null;
		MarksheetBean existBean = findByRoll(bean.getRoll());
		if (existBean != null && existBean.getId()!=bean.getId()) {
			throw new RuntimeException("Data already inserted");
		}
		
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn
					.prepareStatement("Update stmarks set roll=?,name=?,phy=?,chem=?,maths=? where id=?");
			pstmt.setInt(1, bean.getRoll());
			pstmt.setString(2, bean.getName());
			pstmt.setInt(3, bean.getPhysics());
			pstmt.setInt(4, bean.getChemistry());
			pstmt.setInt(5, bean.getMaths());
			pstmt.setInt(6, bean.getId());

			pstmt.executeUpdate();
			System.out.println("Record update Successfully");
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
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("Delete from stmarks where id=?");
			pstmt.setInt(1, id);

			pstmt.executeUpdate();
			System.out.println("Record deleted Successfully");
			conn.commit();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public List<MarksheetBean> search(MarksheetBean bean, int pageNo, int pageSize) {
		List<MarksheetBean> list = new ArrayList<MarksheetBean>();
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			StringBuffer sql = new StringBuffer("Select * from stmarks where 1=1");

			if (bean != null) {
				if (bean.getId() > 0) {
					sql.append(" and id=" + bean.getId());
				}
				if (bean.getRoll() > 0) {
					sql.append(" and roll=" + bean.getRoll());
				}
				if (bean.getName() != null && bean.getName().length() > 0) {
					sql.append(" and name like '" + bean.getName() + "%'");
				}
				if (bean.getPhysics() > 0) {
					sql.append(" and phy=" + bean.getPhysics());
				}
				if (bean.getChemistry() > 0) {
					sql.append(" and chem=" + bean.getChemistry());
				}
				if (bean.getMaths() > 0) {
					sql.append(" and maths=" + bean.getMaths());
				}

			}
			if (pageNo > 0) {
				int index = (pageNo - 1) * pageSize;
				sql.append(" limit " + index + " , " + pageSize);

			}
			System.out.println("Sql=====>" + sql.toString());

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean=new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll(rs.getInt("roll"));
				bean.setName(rs.getString("name"));
				bean.setPhysics(rs.getInt("phy"));
				bean.setChemistry(rs.getInt("chem"));
				bean.setMaths(rs.getInt("maths"));
				bean.setLogin(rs.getString("login"));
				list.add(bean);
			}
			System.out.println("Record Search Successfully");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return list;

	}

	public MarksheetBean findByRoll(int roll) {
		MarksheetBean bean = null;
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select * from stmarks where id=?");
			pstmt.setInt(1, roll);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean=new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRoll(rs.getInt("roll"));
				bean.setName(rs.getString("name"));
				bean.setPhysics(rs.getInt("phy"));
				bean.setChemistry(rs.getInt("chem"));
				bean.setMaths(rs.getInt("maths"));
			}

			System.out.println("Record Search Successfully");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return bean;
	}

	public int nextPk() {
		Connection conn = null;
		int pk = 0;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select max(id) as id from stmarks");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt("id");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;
	}

}
