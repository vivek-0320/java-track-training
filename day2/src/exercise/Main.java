package exercise;

public class Main {
	

	
	public static void main(String[] args) {
		// Exercise 1 - Square
		int a = 5;
		NumberOperation square = (num) -> num * num;
		System.out.println("Square of " + a + " is: " + square.getSquare(a));
		
		// Exercise 2 - Calculator
		int x = 10;
		int y = 20;
		Calculator calculator = (num1, num2) -> num1 + num2;
		System.out.println("Sum of " + x + " and " + y + " is: " + calculator.add(x, y));
		
		// Exercise 3 - Number Checker
		int number = 15;
		NumberChecker checker = (num) -> num % 2 == 0;
		if (checker.isEven(number)) {
			System.out.println(number + " is even.");
		} else {
			System.out.println(number + " is odd.");
		}
	
	}
}
