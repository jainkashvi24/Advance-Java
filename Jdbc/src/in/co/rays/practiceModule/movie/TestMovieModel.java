package in.co.rays.practiceModule.movie;

import java.sql.SQLException;

public class TestMovieModel {
	
	public static void main(String[] args) {
		try {
			testAdd();
			//testNextPk();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

	

	public static void testAdd() throws SQLException {
		MovieModel mm=new MovieModel();
		MovieBean bean=new MovieBean();
		bean.setId(mm.nextPk());
		bean.setName("3idiots");
		bean.setSeatNo("c5");
		bean.setShowTime("11:50 a.m");
		bean.setPrice(600);
		
		mm.add(bean);
		
	}

}
