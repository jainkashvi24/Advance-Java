package in.co.rays.preparedStatement.employee;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestEmployeeModal {
	public static void main(String[] args) throws Exception {
		// testCreate();
		//testAdd();
		//testUpdate();
		testSearch();
	}
	public static void testCreate() throws Exception {
		EmployeeModal em = new EmployeeModal();
		em.create();
	}

	public static void testAdd() throws Exception {
		SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
		EmployeeModal em = new EmployeeModal();
		em.add(1, "Kashvi", "cs", 5000000, sf.parse("2026-11-24"));
	}
	
	public static void testUpdate() throws SQLException, ParseException {
		EmployeeModal em=new EmployeeModal();
		SimpleDateFormat sf=new SimpleDateFormat("yyyy-MM-dd");
		em.update(1, "Kashvi", "cs", 5000000, sf.parse("2026-11-24"));
	}
	
	public static void testSearch() throws SQLException {
		EmployeeModal em=new EmployeeModal();
		em.read();
	}
	

}
