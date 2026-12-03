package in.co.rays.practiceModule.car;

public class CarBean {

	private int id;
	private String carModal;
	private String customerName;
	private double rentPerDay;
	private int days;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCarModal() {
		return carModal;
	}

	public void setCarModal(String carModal) {
		this.carModal = carModal;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public double getRentPerDay() {
		return rentPerDay;
	}

	public void setRentPerDay(double rentPerDay) {
		this.rentPerDay = rentPerDay;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

}
