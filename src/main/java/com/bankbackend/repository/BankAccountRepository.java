package com.bankbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bankbackend.entity.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
}