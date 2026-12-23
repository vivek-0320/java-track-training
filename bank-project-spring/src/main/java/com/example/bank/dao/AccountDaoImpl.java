package com.example.bank.dao;

import com.example.bank.entity.Account;
import com.example.bank.exception.AccountNotFoundException;
import com.example.bank.exception.DuplicateAccountException;
import com.example.bank.exception.GenericException;
import com.example.bank.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountDaoImpl implements AccountDao {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account createAccount(Account account) {
        if (accountRepository.existsByAccountNumber(account.getAccountNumber()))
            throw new DuplicateAccountException("Account already exists with ACC Number : " + account.getAccountNumber());
        return accountRepository.save(account);
    }

    @Override
    public Account getAccount(String accountNumber) {
        return accountRepository.getByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account not found with ACC Number : " + accountNumber));
    }

    @Override
    public List<Account> getAll() {
        return accountRepository.findAll();
    }

    @Override
    @Transactional
    public Account updateAccount(String accountNumber, Account account) {
        Account exists = getAccount(accountNumber);
        exists.setFullName(account.getFullName() == null ? exists.getFullName() : account.getFullName());
        exists.setAccountType(account.getAccountType() == null ? exists.getAccountType() : account.getAccountType());
        exists.setBalance(account.getBalance() == null ? exists.getBalance() : account.getBalance());
        return exists;
    }

    @Override
    @Transactional
    public void deleteAccount(String accountNumber) {
        Account exists = getAccount(accountNumber);
        accountRepository.deleteById(accountNumber);
    }

    @Override
    @Transactional
    public Account deposit(String accountNumber, double amount) {
        Account exists = getAccount(accountNumber);
        if(amount <= 0)
            throw new GenericException("Amount should be greater than 0");
        exists.setBalance(exists.getBalance()+amount);
        return exists;
    }

    @Override
    @Transactional
    public Account withdraw(String accountNumber, double amount) {
        Account exists = getAccount(accountNumber);
        if(amount <= 0)
            throw new GenericException("Amount should be greater than 0");
        if(amount > exists.getBalance())
            throw new GenericException("Amount should be less than Account Balance");
        exists.setBalance(exists.getBalance()-amount);
        return exists;
    }
}
