package in.co.rays.preparedStatement.students;

import java.sql.SQLException;

public class TestStudentMarkSheetModal {

	public static void main(String[] args) throws SQLException {
		// testCreate();
		// testAdd();
		// testUpdate();
		// testRead();
		 testDelete();
	}

	public static void testCreate() throws SQLException {
		StudentMarkSheetModal st = new StudentMarkSheetModal();
		st.create();
	}

	public static void testAdd() throws SQLException {
		StudentMarkSheetModal st = new StudentMarkSheetModal();
		st.add(1, 101, "Kashvi", 85, 75, 95);
	}

	public static void testUpdate() throws SQLException {
		StudentMarkSheetModal st = new StudentMarkSheetModal();
		st.update(1, 101, "Neha", 85, 75, 95);
	}

	public static void testRead() throws SQLException {
		StudentMarkSheetModal st = new StudentMarkSheetModal();
		st.read();
	}

	public static void testDelete() throws SQLException {
		StudentMarkSheetModal st = new StudentMarkSheetModal();
		st.delete(1);
	}

}
