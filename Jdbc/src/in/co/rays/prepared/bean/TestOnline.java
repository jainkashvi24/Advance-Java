package in.co.rays.prepared.bean;

import java.sql.SQLException;

public class TestOnline {
	public static void main(String[] args) {
		try {
			// testInsert();
			// testUpdate();
			// testDelete();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testInsert() throws SQLException {
		OnlineBean bean = new OnlineBean();
		OnlineModal om = new OnlineModal();

		bean.setId(1);
		bean.setName("Charger");
		bean.setPrice(1000);
		bean.setCategory("electronic");
		bean.setStock(10);
		om.insert(bean);
	}

	public static void testUpdate() throws SQLException {
		OnlineBean bean = new OnlineBean();
		OnlineModal om = new OnlineModal();
		bean.setId(1);
		bean.setName("Mobile");
		bean.setPrice(50000);
		bean.setCategory("electronics");
		bean.setStock(10);
		om.update(bean);

	}

	public static void testDelete() throws SQLException {
		OnlineModal om = new OnlineModal();
		om.delete(1);
	}

}
