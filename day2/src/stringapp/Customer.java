package stringapp;

public class Customer {

	private int customerId;
	private String customerName;

	private String city;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Customer(int customerId, String customerName, String city) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;

		this.city = city;
	}

	public void displayCustomerDetails() {
		System.out.println("Customer ID " + customerId);
		System.out.println("Customer Name " + customerName);

		System.out.println("Customer City " + city);
	}

}