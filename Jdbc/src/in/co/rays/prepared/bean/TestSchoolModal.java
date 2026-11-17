package in.co.rays.prepared.bean;

import java.sql.SQLException;

public class TestSchoolModal {

	public static void main(String[] args) {
		try {
			// testAdd();

			// testUpdate();
			// testDelete();
			// testFindByPk();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException {
		SchoolModal sm = new SchoolModal();
		SchoolBean bean = new SchoolBean();

		bean.setId(1);
		bean.setName("SDPS");
		bean.setAddress("Indore");
		bean.setTotalStudent(1000);
		bean.setPrincipal("Kashvi");
		sm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		SchoolModal sm = new SchoolModal();
		SchoolBean bean = new SchoolBean();

		bean.setId(1);
		bean.setName("AMN");
		bean.setAddress("Indore");
		bean.setTotalStudent(1000);
		bean.setPrincipal("Kashvi");
		sm.update(bean);
	}

	public static void testDelete() throws SQLException {
		SchoolModal sm = new SchoolModal();
		sm.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		SchoolModal sm = new SchoolModal();
		SchoolBean bean = new SchoolBean();
		bean = sm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getName() + " " + bean.getAddress() + " "
					+ bean.getTotalStudent() + " " + bean.getPrincipal());
		}

	}

}
