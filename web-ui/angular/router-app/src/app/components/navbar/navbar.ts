import { Component } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-navbar',
  imports: [RouterLinkActive,RouterLink],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar {
  constructor(
    private readonly auth: Auth,
    private readonly router: Router,
  ) {}

  get isAuthenticated(): boolean {
    return this.auth.checklogin();
  }

  signOut(): void {
    this.auth.logout();
    void this.router.navigate(['/login']);
  }
}