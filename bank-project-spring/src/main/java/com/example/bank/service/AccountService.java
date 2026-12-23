package com.example.bank.service;

import com.example.bank.entity.Account;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);

    Account getAccount(String accountNumber);

    List<Account> getAll();

    Account updateAccount(String accountNumber, Account account);

    void deleteAccount(String accountNumber);

    Account deposit(String accountNumber, Double amount);

    Account withdraw(String accountNumber, Double amount);
}
