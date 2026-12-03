package in.co.rays.practiceModule.student;

import java.sql.SQLException;

public class TestStudentModel {

	public static void main(String[] args) throws SQLException {
		// testAdd();
		// testUpdate();
		// testDelete();
		// testFindByPk();
		// testFindByLogin();
		testFindByAuthentication();
	}

	public static void testAdd() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModel sm = new StudentMarksModel();

		bean.setId(3);
		bean.setName("Anjali");
		bean.setRoll(103);
		bean.setPhy(85);
		bean.setChem(85);
		bean.setMaths(85);
		int i = sm.add(bean);
		System.out.println(i);
	}

	public static void testUpdate() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModel sm = new StudentMarksModel();
		bean.setId(3);
		bean.setRoll(103);
		bean.setName("Saloni");
		bean.setPhy(85);
		bean.setChem(85);
		bean.setMaths(85);
		sm.update(bean);

	}

	public static void testDelete() throws SQLException {

		StudentMarksModel sm = new StudentMarksModel();

		sm.delete(3);
	}

	public static void testFindByPk() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModel sm = new StudentMarksModel();

		bean = sm.findByPk(1);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getRoll());
			System.out.println(bean.getName());
			System.out.println(bean.getPhy());
			System.out.println(bean.getChem());
			System.out.println(bean.getMaths());
			System.out.println(bean.getLogin());
		} else {
			System.out.println("Student Record Not Found");
		}
	}

	public static void testFindByLogin() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModel sm = new StudentMarksModel();
		String s = "kashvijain@gmail.com";
		bean = sm.findByLogin(s);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getRoll());
			System.out.println(bean.getName());
			System.out.println(bean.getPhy());
			System.out.println(bean.getChem());
			System.out.println(bean.getMaths());
			System.out.println(bean.getLogin());
		} else {
			System.out.println("Record Not Found");
		}

	}

	public static void testFindByAuthentication() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModel sm = new StudentMarksModel();
		String s = "kashvijain@gmail.com";
		String p = "pass@123";
		bean = sm.findByAuthentication(s, p);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getRoll());
			System.out.println(bean.getName());
			System.out.println(bean.getPhy());
			System.out.println(bean.getChem());
			System.out.println(bean.getMaths());
			System.out.println(bean.getLogin());
		} else {
			System.out.println("Record Not Found");
		}

	}

}
