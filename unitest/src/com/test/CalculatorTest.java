package com.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@DisplayName("Calculator Service Test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

class CalculatorTest {

	private CalculatorService calculatorService = new CalculatorServiceImpl();
	private Calculator calculator = new Calculator(10, 5);

	@BeforeAll
	static void setup() {
		System.out.println("Before All");
	}

	@BeforeEach
	void init() {
		System.out.println("Before Each");
	}

	@Test
	@DisplayName("Test Addition")
	void testAdd() {
		int result = calculatorService.add(calculator);
		assertEquals(15, result);
	}

	@Test
	@DisplayName("Test Subtraction")
	void testSubtract() {
		int result = calculatorService.subtract(calculator);
		assertEquals(5, result);
	}

	@Test
	@DisplayName("Test Multiplication")
	@Order(1)
	void testMultiply() {
		int result = calculatorService.multiply(calculator);
		assertEquals(50, result);
	}

	@Test
	@DisplayName("Test Division")
	void testDivide() {
		int result = calculatorService.divide(calculator);
		assertEquals(2, result);
	}

	@AfterEach
	void tearDown() {
		System.out.println("After Each");
	}

	@AfterAll
	static void cleanup() {
		System.out.println("After All");
	}

}
