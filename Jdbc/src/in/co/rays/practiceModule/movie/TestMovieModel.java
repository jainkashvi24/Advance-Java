package in.co.rays.practiceModule.movie;

import java.sql.SQLException;

public class TestMovieModel {

	public static void main(String[] args) {
		try {
			// testAdd();
			// testNextPk();
			// testUpdate();
			// testDelete();
			testFindByPk();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static void testAdd() throws SQLException {
		MovieModel mm = new MovieModel();
		MovieBean bean = new MovieBean();
		bean.setId(mm.nextPk());
		bean.setName("3idiots");
		bean.setSeatNo("c5");
		bean.setShowTime("11:50 a.m");
		bean.setPrice(600);

		mm.add(bean);

	}

	public static void testUpdate() throws SQLException {
		MovieModel mm = new MovieModel();
		MovieBean bean = new MovieBean();
		bean.setId(1);
		bean.setName("Ramayan");
		bean.setSeatNo("a5");
		bean.setShowTime("01:00 p.m");
		bean.setPrice(800);

		mm.update(bean);
	}

	public static void testDelete() throws SQLException {
		MovieModel mm = new MovieModel();
		mm.delete(2);
	}

	public static void testFindByPk() throws SQLException {
		MovieModel mm = new MovieModel();
		MovieBean bean = mm.findByPk(1);
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getName());
			System.out.println(bean.getSeatNo());
			System.out.println(bean.getShowTime());
			System.out.println(bean.getPrice());
		}

	}

}
