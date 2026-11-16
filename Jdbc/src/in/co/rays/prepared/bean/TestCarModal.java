package in.co.rays.prepared.bean;

import java.sql.SQLException;

public class TestCarModal {

	public static void main(String[] args) {
		try {
			// testAdd();
			// testUpdate();
			// testDelete();
			testFindByPk();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException {

		CarModal cm = new CarModal();
		CarBean bean = new CarBean();
		bean.setId(1);
		bean.setCarModal("BMW");
		bean.setCustomerName("Kashvi");
		bean.setRentPerDay(10000);
		bean.setDays(10);

		cm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		CarModal cm = new CarModal();
		CarBean bean = new CarBean();

		bean.setId(1);
		bean.setCarModal("Lamborgini");
		bean.setCustomerName("Kashvi");
		bean.setRentPerDay(20000);
		bean.setDays(10);

		cm.update(bean);

	}

	public static void testDelete() throws SQLException {

		CarModal cm = new CarModal();
		cm.delete(1);
	}

	public static void testFindByPk() throws SQLException {

		CarModal cm = new CarModal();
		CarBean bean = new CarBean();
		bean = cm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getCarModal() + " " + bean.getCustomerName() + " "
					+ bean.getRentPerDay() + " " + bean.getDays());
		}

	}

}
