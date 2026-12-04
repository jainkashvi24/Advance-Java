package com.rays.test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

public class TestUserModel {
	public static void main(String[] args) {
		try {
			// testAdd();
			// testUpdate();
			// testDelete();
			// testSearch();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void testAdd() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		UserModel um = new UserModel();
		UserBean bean = new UserBean();
		bean.setId(1);
		bean.setFirstName("Kashvi");
		bean.setLastName("Jain");
		bean.setLogin("kashvijain2409@gmail.com");
		bean.setPassword("Pass123");
		bean.setDob(sdf.parse("2002/11/24"));
		um.add(bean);
	}

	public static void testUpdate() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");

		UserModel um = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(1);
		bean.setFirstName("Saloni");
		bean.setLastName("Jain");
		bean.setLogin("salonijain2409@gmail.com");
		bean.setPassword("Pass123");
		bean.setDob(sdf.parse("2002/11/24"));

		um.update(bean);

	}

	public static void testDelete() {

		UserModel um = new UserModel();

		um.delete(1);

	}

	public static void testSearch() {
		UserModel um = new UserModel();
		UserBean bean = new UserBean();

		bean.setFirstName("h");

		List<UserBean> list = um.search(bean, 1, 5);

		for (UserBean user : list) {
			System.out.println(user.getId());
			System.out.println(user.getFirstName());
			System.out.println(user.getLastName());
			System.out.println(user.getLogin());
			System.out.println(user.getPassword());
			System.out.println(user.getDob());
		}
	}

}
