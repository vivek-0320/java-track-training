import { Injectable } from '@angular/core';

interface UserAccount {
  name: string;
  username: string;
  email: string;
  password: string;
}

@Injectable({
  providedIn: 'root',
})
export class Auth {
  private readonly accounts: UserAccount[] = [
    {
      name: 'Administrator',
      username: 'admin',
      email: 'admin@example.com',
      password: '1234',
    },
  ];
  private isLoggedIn = false;

  login(username: string, password: string): boolean {
    const normalizedUsername = username.trim().toLowerCase();
    const account = this.accounts.find(
      (user) => user.username === normalizedUsername && user.password === password,
    );
    if (!account) {
      return false;
    }

    this.isLoggedIn = true;
    return this.isLoggedIn;
  }

  register(name: string, username: string, email: string, password: string): boolean {
    const normalizedUsername = username.trim().toLowerCase();
    const normalizedEmail = email.trim().toLowerCase();
    const accountExists = this.accounts.some(
      (user) => user.username === normalizedUsername || user.email === normalizedEmail,
    );
    if (accountExists) {
      return false;
    }

    this.accounts.push({
      name: name.trim(),
      username: normalizedUsername,
      email: normalizedEmail,
      password,
    });
    return true;
  }

  checklogin(): boolean {
    return this.isLoggedIn;
  }

  logout(): boolean {
    this.isLoggedIn = false;
    return this.isLoggedIn;
  }
}
