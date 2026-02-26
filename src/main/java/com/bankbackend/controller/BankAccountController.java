package com.bankbackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bankbackend.entity.BankAccount;
import com.bankbackend.service.BankAccountService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:3000")
public class BankAccountController {

    @Autowired
    private BankAccountService service;

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return service.createAccount(account);
    }
    
    

    // ✅ ADD THIS METHOD
    @GetMapping
    public List<BankAccount> getAllAccounts() {
        return service.getAllAccounts();
    }
    
    @GetMapping("/")
    public String home() {
        return "Application is running!";
    }

    @GetMapping("/{id}")
    public Optional<BankAccount> getAccount(@PathVariable Long id) {
        return service.getAccount(id);
    }

    @PutMapping("/{id}/deposit")
    public BankAccount deposit(@PathVariable Long id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw")
    public BankAccount withdraw(@PathVariable Long id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }
}