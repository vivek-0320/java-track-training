import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  username = sessionStorage.getItem('flight-username') ?? '';
  isAuthenticated = this.username === 'admin';

  login(username: string, password: string): boolean {
    if (username === 'admin' && password === '1234') {
      this.username = username;
      this.isAuthenticated = true;
      sessionStorage.setItem('flight-username', username);
      return true;
    }

    return false;
  }

  logout(): void {
    this.isAuthenticated = false;
    this.username = '';
    sessionStorage.removeItem('flight-username');
  }
}
