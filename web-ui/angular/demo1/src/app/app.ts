import { Component, signal } from '@angular/core';
import { Mainapp } from './components/mainapp/mainapp';
import { Product } from './components/product/product';

@Component({
  imports: [Product],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('demo1');
  username = "Vivek"
}
