import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  // -------------------- STATE --------------------
  // BehaviorSubject to track login state
  private loggedIn = new BehaviorSubject<boolean>(false);

  // Observable for components to subscribe to
  isLoggedIn$ = this.loggedIn.asObservable();

  // -------------------- CONSTRUCTOR --------------------
  constructor() {
    // Only access localStorage if running in a browser
    let token: string | null = null;
    if (typeof window !== 'undefined' && window.localStorage) {
      token = localStorage.getItem('token');
    }
    // Initialize login state based on stored token
    this.loggedIn.next(!!token);
  }

  // -------------------- LOGIN --------------------
  login(token: string) {
    if (typeof window !== 'undefined' && window.localStorage) {
      localStorage.setItem('token', token);
    }
    // Update login state
    this.loggedIn.next(true);
  }

  // -------------------- LOGOUT --------------------
  logout() {
    if (typeof window !== 'undefined' && window.localStorage) {
      localStorage.removeItem('token');
    }
    // Update login state
    this.loggedIn.next(false);
  }

  // -------------------- CHECK AUTHENTICATION --------------------
  isAuthenticated(): boolean {
    return this.loggedIn.value;
  }
}
