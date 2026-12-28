import { Auth } from './auth';

describe('Auth', () => {
  it('allows a registered account to sign in', () => {
    const auth = new Auth();

    expect(auth.register('Casey Example', 'casey', 'casey@example.com', 'password123')).toBe(true);
    expect(auth.login('casey', 'password123')).toBe(true);
    expect(auth.checklogin()).toBe(true);
  });

  it('rejects duplicate usernames or email addresses', () => {
    const auth = new Auth();

    auth.register('Casey Example', 'casey', 'casey@example.com', 'password123');

    expect(auth.register('Another Name', 'casey', 'other@example.com', 'password456')).toBe(false);
    expect(auth.register('Another Name', 'another', 'casey@example.com', 'password456')).toBe(false);
  });
});
