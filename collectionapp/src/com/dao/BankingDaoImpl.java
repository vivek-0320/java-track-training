package com.dao;

import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

import java.util.ArrayList;
import java.util.List;

public class BankingDaoImpl implements BankingDAO {

	private static  List<BankAccount> accounts = new ArrayList<BankAccount>();
	
	static {
		accounts.addAll(List.of(
				new BankAccount(101, "Sudip", 1000, AccountType.SAVING_ACCOUNT),
				new BankAccount(102, "Mehek", 200, AccountType.SALARY_ACCOUNT),
				new BankAccount(103, "Sripalli", 3000, AccountType.SAVING_ACCOUNT),
				new BankAccount(104, "amit", 1000, AccountType.CURRENT_ACCOUNT)
				));
		System.out.println("====================");
		System.out.println("Accounts Loaded");
		System.out.println("====================");
	}

	@Override
	public void createAccount(BankAccount account) throws BankException {
		if (account.balance() < 0) {
			throw new BankException("Invalid opening balance");
		}
		for (BankAccount existing : accounts) {
			if (existing.accountNumber() == account.accountNumber()) {
				throw new BankException("Account Already Exist");
			}
		}
		accounts.add(account);
		System.out.println("Account created Sucessfully");
	}

	@Override
	public List<BankAccount> loadAllAccounts() {
		return accounts;
	}

	@Override
	public BankAccount searchAccount(int accNo) throws BankException {
		for (BankAccount existing : accounts) {
			if (existing.accountNumber() == accNo) {
				return existing;
			}
		}
		throw new BankException("Account Not Found");
	}

	@Override
	public void deleteAccount(int accNo) throws BankException {
		BankAccount account = searchAccount(accNo);
		accounts.remove(account);
	}

	@Override
	public List<BankAccount> getAccountsByType(AccountType accountType) {
		return accounts.stream().filter(account -> account.accountType() == accountType).toList();
	}

	@Override
	public void updateAccount(int accNo, double newBalance) throws BankException {
		int idx = findAccountIndex(accNo);
		if (idx == -1) {
			throw new BankException("Account not found for updation");
		}
		BankAccount existing = accounts.get(idx);
		BankAccount updatedAccount = new BankAccount(existing.accountNumber(), existing.name(), newBalance,
				existing.accountType());
		accounts.set(idx, updatedAccount);
		System.out.println("Account updated successfully");

	}

	@Override
	public List<BankAccount> getHighBalanceAccounts(double amount) {
		return accounts.stream().filter(account -> account.balance() >= amount).toList();
	}

	@Override
	public void updateAccount(int accNo, String newName) throws BankException {
		int idx = findAccountIndex(accNo);
		if (idx == -1) {
			throw new BankException("Account not found for updation");
		}
		BankAccount existing = accounts.get(idx);
		BankAccount updatedAccount = new BankAccount(existing.accountNumber(), newName, existing.balance(),
				existing.accountType());
		accounts.set(idx, updatedAccount);
		System.out.println("Account updated successfully");

	}

	@Override
	public void updateAccount(int accNo, double newBalance, String newName) throws BankException {
		int idx = findAccountIndex(accNo);
		if (idx == -1) {
			throw new BankException("Account not found for updation");
		}
		BankAccount existing = accounts.get(idx);
		BankAccount updatedAccount = new BankAccount(existing.accountNumber(), newName, newBalance,
				existing.accountType());
		accounts.set(idx, updatedAccount);
		System.out.println("Account updated successfully");

	}

	@Override
	public void updateAccount(int accNo, AccountType newAccountType) throws BankException {
		int idx = findAccountIndex(accNo);
		if (idx == -1) {
			throw new BankException("Account not found for updation");
		}
		BankAccount existing = accounts.get(idx);
		BankAccount updatedAccount = new BankAccount(existing.accountNumber(), existing.name(), existing.balance(),
				newAccountType);
		accounts.set(idx, updatedAccount);
		System.out.println("Account updated successfully");
		return;

	}

	private int findAccountIndex(int accNo) {
		for (int i = 0; i < accounts.size(); i++) {
			if (accounts.get(i).accountNumber() == accNo) {
				return i;
			}
		}
		return -1;
	}

}
