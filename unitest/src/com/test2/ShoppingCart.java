package com.test2;

public interface ShoppingCart {
	
	void addProduct(Product product);
	void removeProduct(int pid);
	double calculateTotal();
	int getProductCount();

}
