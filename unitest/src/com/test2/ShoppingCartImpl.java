package com.test2;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartImpl implements ShoppingCart {

	List<Product> products;

	public ShoppingCartImpl() {
		this.products = new ArrayList<>();
	}

	@Override
	public void addProduct(Product product) {
		// TODO Auto-generated method stub
		products.add(product);

	}

	@Override
	public void removeProduct(int pid) {
		// TODO Auto-generated method stub
		products.removeIf(product -> product.getProductId() == pid);

	}

	@Override
	public double calculateTotal() {
		// TODO Auto-generated method stub
		return products.stream().mapToDouble(Product::getPrice).sum();
	}

	@Override
	public int getProductCount() {
		return products.size();
	}

}
