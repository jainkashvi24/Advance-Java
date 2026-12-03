package in.co.rays.practiceModule.school;

import java.sql.SQLException;

public class TestSchoolModel {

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
		SchoolModel sm = new SchoolModel();
		SchoolBean bean = new SchoolBean();

		bean.setId(1);
		bean.setName("SDPS");
		bean.setAddress("Indore");
		bean.setTotalStudent(1000);
		bean.setPrincipal("Kashvi");
		sm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		SchoolModel sm = new SchoolModel();
		SchoolBean bean = new SchoolBean();

		bean.setId(1);
		bean.setName("AMN");
		bean.setAddress("Indore");
		bean.setTotalStudent(1000);
		bean.setPrincipal("Kashvi");
		sm.update(bean);
	}

	public static void testDelete() throws SQLException {
		SchoolModel sm = new SchoolModel();
		sm.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		SchoolModel sm = new SchoolModel();
		SchoolBean bean = new SchoolBean();
		bean = sm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getName() + " " + bean.getAddress() + " "
					+ bean.getTotalStudent() + " " + bean.getPrincipal());
		}

	}

}
