package exceptiondemo;

public class Customer {

	private final int customerId;
	private String customerName;
	private int age;
	private String city;

	public Customer(int customerId, String customerName, int age, String city) {
		if(age < 18) {
			throw new InvalidCustomerAgeException("Age should be above 18");
		}
		this.customerId = customerId;
		this.customerName = customerName;
		this.age = age;
		this.city = city;
	}

	public int getCustomerId() {
		return customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void displayCustomerDetails() {
		System.out.println("Customer ID   : " + customerId);
		System.out.println("Customer Name : " + customerName);
		System.out.println("Customer Age  : " + age);
		System.out.println("Customer City : " + city);
	}

}