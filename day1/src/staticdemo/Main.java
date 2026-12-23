package staticdemo;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Customer.displayCompanyInfo();
		Customer c1 = new Customer(111, "A", 25, "Pune");
		Customer c2 = new Customer(222, "B", 55, "Mumbai");
		Customer c3 = new Customer(333, "A", 45, "Pune");
		InsurancePolicy i1 = new InsurancePolicy(5001, 500000, 2, c1);
		InsurancePolicy i2 = new InsurancePolicy(5002, 1500000, 1, c2);
		InsurancePolicy i3 = new InsurancePolicy(5003, 1000000, 1, c1);
		InsurancePolicy i4 = new InsurancePolicy(5004, 1000000, 3, c3);
		InsurancePolicy i5 = new InsurancePolicy(5005, 1500000, 3, c2);

		i1 = null;
		i2 = null;
		i3 = null;

		System.gc();

		InsurancePolicy.displayTotalPolicies();
//
//		Customer c1 = new Customer(101, "Rahul", 35, "Pune");
//		Customer c2 = new Customer(102, "Amit", 40, "Mumbai");
//
//		c1.companyName = "XYZ Insurance";
//
//		System.out.println(c2.companyName);
//		
//		Customer c1 = new Customer(111, "A", 25, "Pune");
//		Customer c2 = c1;
//		Customer c3 = c2;
//		
//		System.out.println("City of c1: "+c1.getCity());
//		System.out.println("City of c2: "+c2.getCity());
//		System.out.println("City of c3: "+c3.getCity());
//		
//		
//		c3.setCity("Mumbai");
//		
//		System.out.println("After modification");
//		System.out.println("City of c1: "+c1.getCity());
//		System.out.println("City of c2: "+c2.getCity());
//		System.out.println("City of c3: "+c3.getCity());

	}
}
