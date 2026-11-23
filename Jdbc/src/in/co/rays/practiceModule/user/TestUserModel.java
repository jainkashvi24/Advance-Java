package in.co.rays.practiceModule.user;

import java.sql.SQLException;

public class TestUserModel {

	public static void main(String[] args) {
		try {
			testAdd();
			testUpdate();
			testDelete();
			testFindByPk();
			testFindByLogin();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException {
		UserModel um = new UserModel();
		UserBean bean = new UserBean();
		bean.setId(1);
		um.add(bean);
	}

	public static void testUpdate() {
	}

	public static void testDelete() {
	}

	public static void testFindByPk() {
	}

	public static void testFindByLogin() {
	}

}
