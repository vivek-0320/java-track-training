import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { TemplateForm } from './forms/template-form/template-form';

@Component({
  imports: [TemplateForm],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('form-demo');
}
