import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class ProductData {
  private products = [
    { id: 1, name: 'Laptop', category: 'Electronics', price: 55000 },
    { id: 2, name: 'Shirt', category: 'Clothing', price: 1200 },
    { id: 3, name: 'Mobile', category: 'Electronics', price: 25000 },
    { id: 4, name: 'Shoes', category: 'Footwear', price: 2500 },
    { id: 5, name: 'Jeans', category: 'Clothing', price: 1800 }
  ];

  getProducts() {
    return this.products;
  }

  getCategories() {
    return [...new Set(this.products.map(product => product.category))];
  }

  getProductsByCategory(category: string) {
    if(category === "All") {
      return this.products;
    }
    return this.products.filter(product => product.category === category);
  }

}
