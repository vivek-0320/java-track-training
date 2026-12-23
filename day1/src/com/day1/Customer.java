package com.day1;


public class Customer {

	private int id;
	private String name;
	private int age;
	private String city;
	private String email;
	private String mobileNo;
	private String gender;

	public Customer(int id, String name, int age, String city, String email, String mobileNo, String gender) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.city = city;
		this.email = email;
		this.mobileNo = mobileNo;
		this.gender = gender;
	}
	
	public Customer(int id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.city = "Pune";
		this.email = "abc@default.com";
		this.mobileNo = "0000";
		this.gender = "NA";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public void displayInfo() {
		System.out.println("Customer ID : " + id);
		System.out.println("Customer Name : " + name);
		System.out.println("Customer Age : " + age);
		System.out.println("Customer City : " + city);
		System.out.println("Customer Email : " + email);
		System.out.println("Customer Mobile No. : " + mobileNo);
		System.out.println("Customer Gender : " + gender);
	}

}
