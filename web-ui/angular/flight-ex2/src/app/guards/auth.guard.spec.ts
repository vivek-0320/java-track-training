import { TestBed } from '@angular/core/testing';
import { Router } from '@angular/router';
import { provideRouter } from '@angular/router';
import { AuthService } from '../services/auth';
import { routes } from '../app.routes';

describe('authGuard', () => {
  beforeEach(() => {
    sessionStorage.removeItem('flight-username');
    TestBed.configureTestingModule({
      providers: [provideRouter(routes)],
    });
  });

  it('redirects unauthenticated dashboard requests to login with the return URL', async () => {
    const router = TestBed.inject(Router);

    await router.navigateByUrl('/dashboard/my-bookings');

    expect(router.url).toBe('/login?returnUrl=%2Fdashboard%2Fmy-bookings');
  });

  it('allows access while signed in and blocks it again after logout', async () => {
    const router = TestBed.inject(Router);
    const auth = TestBed.inject(AuthService);
    auth.login('admin', '1234');

    await router.navigateByUrl('/dashboard/my-bookings');
    expect(router.url).toBe('/dashboard/my-bookings');

    auth.logout();
    await router.navigateByUrl('/dashboard/reports');
    expect(router.url).toBe('/login?returnUrl=%2Fdashboard%2Freports');
  });

  it('keeps the signed-in state after the service is recreated', () => {
    const auth = TestBed.inject(AuthService);

    auth.login('admin', '1234');

    const restoredAuth = new AuthService();
    expect(restoredAuth.isAuthenticated()).toBe(true);
  });
});
