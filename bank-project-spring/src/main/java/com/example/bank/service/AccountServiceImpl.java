package com.example.bank.service;

import com.example.bank.dao.AccountDao;
import com.example.bank.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountDao accountDao;

    @Override
    public Account createAccount(Account account) {
        return accountDao.createAccount(account);
    }

    @Override
    public Account getAccount(String accountNumber) {
        return accountDao.getAccount(accountNumber);
    }

    @Override
    public List<Account> getAll() {
        return accountDao.getAll();
    }

    @Override
    public Account updateAccount(String accountNumber, Account account) {
        return accountDao.updateAccount(accountNumber, account);
    }

    @Override
    public void deleteAccount(String accountNumber) {
        accountDao.deleteAccount(accountNumber);
    }

    @Override
    public Account deposit(String accountNumber, Double amount) {
        return accountDao.deposit(accountNumber, amount);
    }

    @Override
    public Account withdraw(String accountNumber, Double amount) {
        return accountDao.withdraw(accountNumber, amount);
    }
}
