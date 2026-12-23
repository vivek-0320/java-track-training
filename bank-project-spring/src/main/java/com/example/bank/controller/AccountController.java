package com.example.bank.controller;

import com.example.bank.entity.Account;
import com.example.bank.exception.GenericException;
import com.example.bank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping()
    public ResponseEntity<?> getAccounts() {
        List<Account> accounts = accountService.getAll();
        StringBuilder result = new StringBuilder(String.format("%-10s | %-15s | %-10s | %-10s", "Account No.", "Full Name", "Balance", "Type"));
        for (Account a : accounts) {
            result.append("\n").append(String.format("%-10s | %-15s | %-10.2f | %-10s", a.getAccountNumber(), a.getFullName(), a.getBalance(), a.getAccountType()));
        }
        return ResponseEntity.ok(result.toString());
    }

    @PostMapping()
    public ResponseEntity<?> registerAccount(@RequestBody Account account) {
        Account acc = accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(acc);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccounts(@PathVariable String accountNumber) {
        Account a = accountService.getAccount(accountNumber);
        return ResponseEntity.ok(String.format("%-10s | %-15s | %-10s | %-10s", "Account No.", "Full Name", "Balance", "Type") + "\n" + String.format("%-10s | %-15s | %-10.2f | %-10s", a.getAccountNumber(), a.getFullName(), a.getBalance(), a.getAccountType()));
    }

    @PutMapping("/{accountNumber}")
    public ResponseEntity<?> updateAccount(@PathVariable String accountNumber, @RequestBody Account account) {
        Account updated = accountService.updateAccount(accountNumber, account);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<?> deleteUser(@PathVariable String accountNumber) {
        accountService.deleteAccount(accountNumber);
        return ResponseEntity.ok("Account Deleted Successfully");
    }

    @PatchMapping("/{accountNumber}/deposit")
    public ResponseEntity<Account> deposit(
            @PathVariable String accountNumber,
            @RequestBody Map<String, String> request) {
        Double amount = parseValidAmount(request);
        return ResponseEntity.ok(accountService.deposit(accountNumber, amount));
    }

    @PatchMapping("/{accountNumber}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String accountNumber, @RequestBody Map<String, String> request) {
        Double amount = parseValidAmount(request);
        return ResponseEntity.ok(accountService.withdraw(accountNumber, amount));
    }

    private Double parseValidAmount(Map<String, String> request) {
        String rawAmount = request.get("amount");
        if (rawAmount == null || rawAmount.isBlank()) {
            throw new GenericException("Provide amount in the request body");
        }
        try {
            Double amount = Double.valueOf(rawAmount.trim());
            if (amount <= 0) {
                throw new GenericException("Amount must be greater than zero");
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new GenericException("Amount must be a valid number");
        }
    }
}
