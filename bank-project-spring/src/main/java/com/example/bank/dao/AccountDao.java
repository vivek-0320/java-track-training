package com.example.bank.dao;

import com.example.bank.entity.Account;

import java.util.List;

public interface AccountDao {
    Account createAccount(Account account);

    Account getAccount(String accountNumber);

    List<Account> getAll();

    Account updateAccount(String accountNumber, Account account);

    void deleteAccount(String accountNumber);

    Account deposit(String accountNumber, double amount);

    Account withdraw(String accountNumber, double amount);
}
