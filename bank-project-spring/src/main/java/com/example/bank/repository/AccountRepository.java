package com.example.bank.repository;

import com.example.bank.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,String> {
    boolean existsByAccountNumber(String accountNumber);

    Optional<Account> getByAccountNumber(String accountNumber);
}
