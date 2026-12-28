import { ValidatorService } from './validator';

describe('ValidatorService', () => {
  const validator = new ValidatorService();

  it('requires both login fields while retaining the demo credentials', () => {
    expect(validator.validateLogin(' ', '')).toBe('Enter both your username and password.');
    expect(validator.validateLogin('admin', '1234')).toBeNull();
  });

  it('rejects an invalid email and mismatched passwords', () => {
    const details = {
      name: 'Casey Example',
      username: 'casey',
      email: 'not-an-email',
      password: 'password123',
      confirmPassword: 'password321',
    };

    expect(validator.validateRegistration(details)).toBe('Enter a valid email address.');
    expect(validator.validateRegistration({
      ...details,
      email: 'casey@example.com',
    })).toBe('Passwords do not match.');
  });

  it('accepts valid registration details', () => {
    const details = {
      name: 'Casey Example',
      username: 'casey_1',
      email: 'casey@example.com',
      password: 'password123',
      confirmPassword: 'password123',
    };

    expect(validator.validateRegistration(details)).toBeNull();
  });
});
