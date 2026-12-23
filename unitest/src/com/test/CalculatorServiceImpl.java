package com.test;

public class CalculatorServiceImpl implements CalculatorService {

	@Override
	public int add(Calculator calculator) {
		return calculator.getNum1() + calculator.getNum2();
	}

	@Override
	public int subtract(Calculator calculator) {
		return calculator.getNum1() - calculator.getNum2();
	}

	@Override
	public int multiply(Calculator calculator) {
		return calculator.getNum1() * calculator.getNum2();
	}

	@Override
	public int divide(Calculator calculator) {
		if (calculator.getNum2() == 0) {
			throw new ArithmeticException("Division by zero is not allowed.");
		}
		return calculator.getNum1() / calculator.getNum2();
	}

}
