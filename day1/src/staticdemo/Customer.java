package staticdemo;

public class Customer {

	private int customerId;
	private String customerName;
	private int age;
	private String city;

	static String companyAddress;
	static String website;
	
	// static variable
	static String companyName;
	static String supportNumber;
	// static block
	static {
		companyName = "Chubb Insurance";
		supportNumber = "1800-123-456";
		companyAddress = "Bangalore";
		website = "www.chubb.com";
		System.out.println("Insurance Company Configuration Loaded....! ");
	}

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

	public Customer(int customerId, String customerName, int age, String city) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.age = age;
		this.city = city;
	}

	public void displayCustomerDetails() {
		System.out.println("Customer ID " + customerId);
		System.out.println("Customer Name " + customerName);
		System.out.println("Customer Age " + age);
		System.out.println("Customer City " + city);
		System.out.println("Company  " + companyName);
	}

	// static method
	public static void displayCompanyInfo() {
		System.out.println("Company  " + companyName);
		System.out.println("Support " + supportNumber);
		System.out.println("Address  " + companyAddress);
		System.out.println("Website " + website);
	}
}