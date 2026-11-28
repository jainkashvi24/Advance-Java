package in.co.rays.jdbcDataSource.LostFound;

public class TestLostModel {
	
	public static void main(String[] args) {
		//testAdd();
		testDelete();
		//testUpdate();
		//testFindByPk();
		//testSearch();
		//testFindByContact();
	}
	
	public static void testAdd() {
		LostBean bean=new LostBean();
		LostFoundModel lm=new LostFoundModel();
		bean.setId(lm.nextPk());
		bean.setName("Mobile");
		bean.setLocation("Indore");
		bean.setColor("White");
		bean.setContact("9407680564");
		lm.add(bean);
	}
	public static void testDelete() {
		
		LostFoundModel lm=new LostFoundModel();
		lm.delete(3);
	}
	public static void testUpdate() {}
	public static void testFindByPk() {}
	public static void testFindByContact() {}
	public static void testSearch() {}
	

}
