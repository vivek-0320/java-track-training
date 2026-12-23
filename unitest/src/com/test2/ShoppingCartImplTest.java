package com.test2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ShoppingCartImplTest {

	@Test
	void test() {
		ShoppingCartImpl shoppingCart = new ShoppingCartImpl();
		Product product1 = new Product(1, "Product 1", 10.0);
		Product product2 = new Product(2, "Product 2", 20.0);
		
		shoppingCart.addProduct(product1);
		shoppingCart.addProduct(product2);
		
		assertEquals(2, shoppingCart.getProductCount());
		assertEquals(30.0, shoppingCart.calculateTotal());
		
		shoppingCart.removeProduct(1);
		
		assertEquals(1, shoppingCart.getProductCount());
		assertEquals(20.0, shoppingCart.calculateTotal());
	}

}
