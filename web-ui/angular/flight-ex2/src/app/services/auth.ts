import { Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  username = signal(sessionStorage.getItem('flight-username') ?? '');
  isAuthenticated = signal(this.username() === 'admin');

  login(username: string, password: string): boolean {
    if (username === 'admin' && password === '1234') {
      this.username.set(username);
      this.isAuthenticated.set(true);
      sessionStorage.setItem('flight-username', username);
      return true;
    }

    return false;
  }

  logout(): void {
    this.isAuthenticated.set(false);
    this.username.set('');
    sessionStorage.removeItem('flight-username');
  }
}
