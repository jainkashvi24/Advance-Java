package in.co.rays.practiceModule.hotel;

import java.sql.SQLException;

public class TestHotelModel {

	public static void main(String[] args) {
		try {
			testAdd();
			// testUpdate();
			// testDelete();
			// testFindByPk();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException {
		HotelModel hm = new HotelModel();
		HotelBean bean = new HotelBean();
		bean.setId(1);
		bean.setName("Raj Ratan");
		bean.setAddress("Indore");
		bean.setRoomCount(20);
		bean.setRating(5);
		hm.add(bean);
	}

	public static void testUpdate() throws SQLException {
		HotelModel hm = new HotelModel();
		HotelBean bean = new HotelBean();
		bean.setId(2);
		bean.setName("Raj Ratan");
		bean.setAddress("Indore");
		bean.setRoomCount(20);
		bean.setRating(5);
		hm.update(bean);
	}

	public static void testDelete() throws SQLException {
		HotelModel hm = new HotelModel();
		hm.delete(1);
	}

	public static void testFindByPk() throws SQLException {
		HotelModel hm = new HotelModel();
		HotelBean bean = new HotelBean();

		bean = hm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId() + " " + bean.getName() + " " + bean.getAddress() + " " + bean.getRoomCount()
					+ " " + bean.getRating());
		}
	}

}
