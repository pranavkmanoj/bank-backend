package com.bankbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.bankbackend.entity.BankAccount;
import com.bankbackend.repository.BankAccountRepository;

@Service
public class BankAccountService {

    @Autowired
    private BankAccountRepository repo;

    // ✅ Create Account
    public BankAccount createAccount(BankAccount account) {
        return repo.save(account);
    }

    // ✅ Get All Accounts (NEW METHOD)
    public List<BankAccount> getAllAccounts() {
        return repo.findAll();
    }

    // ✅ Get Account By ID
    public Optional<BankAccount> getAccount(Long id) {
        return repo.findById(id);
    }

    // ✅ Deposit
    public BankAccount deposit(Long id, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be greater than 0");
        }

        BankAccount account = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);

        return repo.save(account);
    }

    // ✅ Withdraw
    public BankAccount withdraw(Long id, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Withdraw amount must be greater than 0");
        }

        BankAccount account = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (amount > account.getBalance()) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);

        return repo.save(account);
    }
}