package in.co.rays.practiceModule.user;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class TestUserModel {

	public static void main(String[] args) {
		try {
			// testAdd();
			// testUpdate();
			// testDelete();
			// testFindByPk();
			// testFindByLogin();
			// testSearch();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws Exception {
		SimpleDateFormat sf = new SimpleDateFormat("yyyy/MM/dd");

		UserModel um = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(um.nextPk());
		bean.setFirstName("Kashvi");
		bean.setLastName("Jain");
		bean.setLogin("kashvijain24@gmail.com");
		bean.setPassword("kashvi@123");
		bean.setDob(sf.parse("24-11-2026"));
		um.add(bean);
	}

	public static void testUpdate() throws Exception {
		SimpleDateFormat sf = new SimpleDateFormat("yyyy/MM/dd");

		UserModel um = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(1);
		bean.setFirstName("Kashvi");
		bean.setLastName("Jain");
		bean.setLogin("kashvijain02@gmail.com");
		bean.setPassword("kashvi@123");
		bean.setDob(sf.parse("24-11-2026"));
		um.update(bean);
	}

	public static void testDelete() throws Exception {
		UserModel um = new UserModel();

		um.delete(1);
	}

	public static void testFindByPk() throws Exception {
		UserModel um = new UserModel();
		UserBean bean = um.findByPk(1);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
		}
	}

	public static void testFindByLogin() throws Exception {
		UserModel um = new UserModel();
		UserBean bean = um.findByLogin("kashvi@24gmail.com");

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
		}

	}

	public static void testSearch() throws Exception {
		UserModel um = new UserModel();
		UserBean bean = new UserBean();
		List<UserBean> list = new ArrayList<>();
		um.search(bean, 1, 5);
	}
}
