package in.co.rays.practiceModule.railway;

import java.sql.SQLException;

public class TestRailwayModel {
	
	public static void main(String[] args) {
		try {
			testAdd();
			testUpdate();
			testDelete();
			testFindByPk();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void testAdd() throws SQLException {
		RailwayModel rm=new RailwayModel();
		RailwayBean bean=new RailwayBean();
		bean.setId(106);
		bean.setName("Harshit");
		bean.setTrainNo(12345);
		bean.setSeatNo(45);
		bean.setJourneyDate("30-11-2026");
		rm.add(bean);
	}
	public static void testUpdate() {}
	public static void testDelete() {}
	public static void testFindByPk() {}

}
