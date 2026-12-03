package in.co.rays.practiceModule.food;

import java.sql.SQLException;

public class TestFoodModel {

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

	public static void testAdd() throws SQLException {
		FoodBean bean = new FoodBean();
		FoodModel fm = new FoodModel();
		bean.setId(1);
		bean.setName("Kashvi");
		bean.setFoodItem("Crispy Corn");
		bean.setQuantity(10);
		bean.setTotalPrice(2000);
		fm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		FoodBean bean = new FoodBean();
		FoodModel fm = new FoodModel();
		bean.setId(1);
		bean.setName("Saloni");
		bean.setFoodItem("Crispy Corn");
		bean.setQuantity(10);
		bean.setTotalPrice(2000);
		fm.add(bean);
	}

	public static void testFindByPk() throws SQLException {
		FoodBean bean = new FoodBean();
		FoodModel fm = new FoodModel();
		bean = fm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getName());
			System.out.println(bean.getFoodItem());
			System.out.println(bean.getQuantity());
			System.out.println(bean.getTotalPrice());
		}
	}

	public static void testDelete() throws SQLException {
		FoodModel fm = new FoodModel();
		fm.delete(1);
	}

}
