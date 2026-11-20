package in.co.rays.practiceModule.online;

import java.sql.SQLException;

public class TestOnline {
	public static void main(String[] args) {
		try {
			// testInsert();
			// testUpdate();
			// testDelete();
			// testFindByPk();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testInsert() throws SQLException {
		OnlineBean bean = new OnlineBean();
		OnlineModel om = new OnlineModel();

		bean.setId(1);
		bean.setName("Charger");
		bean.setPrice(1000);
		bean.setCategory("electronic");
		bean.setStock(10);
		om.insert(bean);
	}

	public static void testUpdate() throws SQLException {
		OnlineBean bean = new OnlineBean();
		OnlineModel om = new OnlineModel();
		bean.setId(1);
		bean.setName("Mobile");
		bean.setPrice(50000);
		bean.setCategory("electronics");
		bean.setStock(10);
		om.update(bean);

	}

	public static void testDelete() throws SQLException {
		OnlineModel om = new OnlineModel();
		om.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		OnlineModel om = new OnlineModel();
		OnlineBean bean = new OnlineBean();

		bean = om.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getName());
			System.out.println(bean.getPrice());
			System.out.println(bean.getCategory());
			System.out.println(bean.getStock());
		}
	}

}
