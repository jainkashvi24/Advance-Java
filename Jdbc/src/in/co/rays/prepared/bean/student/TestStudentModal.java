package in.co.rays.prepared.bean.student;

import java.sql.SQLException;

public class TestStudentModal {

	public static void main(String[] args) throws SQLException {
		// testAdd();
		// testUpdate();
		//testDelete();
		testSearch();
	}

	public static void testAdd() throws SQLException {
		StudentBean bean = new StudentBean();
		StudentMarksModal sm = new StudentMarksModal();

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
		StudentMarksModal sm = new StudentMarksModal();
		bean.setId(3);
		bean.setRoll(103);
		bean.setName("Saloni");
		bean.setPhy(85);
		bean.setChem(85);
		bean.setMaths(85);
		sm.update(bean);

	}

	public static void testDelete() throws SQLException {

		StudentBean bean = new StudentBean();
		StudentMarksModal sm = new StudentMarksModal();

		bean.setId(5);
		sm.delete(bean);
	}
	
	public static void testSearch() throws SQLException {
		StudentBean bean=new StudentBean();
		StudentMarksModal sm= new StudentMarksModal();
		
		sm.search();
		
	}
}
