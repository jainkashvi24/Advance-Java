package in.co.rays.practiceModule.atm;

import java.sql.SQLException;

public class TestAtmModel {
	public static void main(String[] args) {
		try {
			testAdd();
			testUpdate();
			testDelete();
			testFindByPk();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private static void testAdd() throws SQLException {

		AtmModel am = new AtmModel();
		AtmBean bean = new AtmBean();
		bean.setId(5);
		bean.setLocation("Hyderabad");
		bean.setBankName("bob");
		bean.setCashAvailable(5000000);
		bean.setStatus("open");
		am.add(bean);
	}

	private static void testUpdate() throws SQLException {

		AtmModel am = new AtmModel();
		AtmBean bean = new AtmBean();
		bean.setId(5);
		bean.setLocation("Hyderabad");
		bean.setBankName("bob");
		bean.setCashAvailable(500000);
		bean.setStatus("open");
		am.update(bean);

	}

	private static void testDelete() throws SQLException {

		AtmModel am = new AtmModel();
		am.delete(5);

	}

	private static void testFindByPk() throws SQLException {

		AtmModel am = new AtmModel();
		AtmBean bean = new AtmBean();
		bean = am.findByPk(4);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getLocation() + " " + bean.getBankName() + " "
					+ bean.getCashAvailable() + " " + " " + bean.getStatus());

		}

	}

}
