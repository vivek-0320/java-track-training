import { Component } from '@angular/core';
import { ProductData } from '../../services/product-data';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule],
  selector: 'app-product',
  styleUrl: './product.css',
  templateUrl: './product.html',
})
export class Product {
  products: any[] = []
  category: string[] = []
  selectedCategory: string = "All"

  constructor(private productData: ProductData) {
    this.products = productData.getProducts();
    this.category = productData.getCategories();
  }

  filterProduct() {
    this.products = this.productData.getProductsByCategory(this.selectedCategory);
  }

  getCountOfProducts() {
    return this.products.length;
  }
}
