package in.co.rays.practiceModule.user;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestUserModel {

	public static void main(String[] args) {
		try {
			// testAdd();
			// testUpdate();
			// testDelete();
			// testFindByPk();
			// testFindByLogin();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException, ParseException {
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

	public static void testDelete() throws SQLException {
		UserModel um=new UserModel();
		um.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		UserModel um=new UserModel();
		um.findByPk(1);
	}

	public static void testFindByLogin() {
	}

}
