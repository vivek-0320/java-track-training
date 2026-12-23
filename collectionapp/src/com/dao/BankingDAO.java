package com.dao;

import java.util.List;

import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

public interface BankingDAO {

	public void createAccount(BankAccount account) throws BankException;

	public List<BankAccount> loadAllAccounts();

	public BankAccount searchAccount(int accNo) throws BankException;

	public void deleteAccount(int accNo) throws BankException;

	public List<BankAccount> getAccountsByType(AccountType accountType);

	public void updateAccount(int accNo, double newBalance) throws BankException;

	public void updateAccount(int accNo, String newName) throws BankException;

	public void updateAccount(int accNo, double newBalance, String newName) throws BankException;

	public void updateAccount(int accNo, AccountType newAccountType) throws BankException;

	public List<BankAccount> getHighBalanceAccounts(double amount);

}
