package in.co.rays.practiceModule.gym;

import java.sql.SQLException;

public class TestGymModel {

	public static void main(String[] args) {
		try {
			testAdd();
			//testUpdate();
			//testDelete();
			//testFindByPk();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void testAdd() throws SQLException {
		GymModel gm = new GymModel();
		GymBean bean = new GymBean();
		bean.setId(1);
		bean.setName("kashvi");
		bean.setAge(24);
		bean.setMembership("yearly");
		bean.setFee(10000);
		gm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		GymModel gm = new GymModel();
		GymBean bean = new GymBean();
		bean.setId(1);
		bean.setName("saloni");
		bean.setAge(24);
		bean.setMembership("yearly");
		bean.setFee(10000);
		gm.update(bean);

	}

	public static void testDelete() throws SQLException {
		GymModel gm = new GymModel();
		gm.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		GymModel gm = new GymModel();
		GymBean bean = new GymBean();
		bean = gm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getName() + " " + bean.getAge() + " " + bean.getMembership()
					+ " " + bean.getFee());
		}

	}

}
