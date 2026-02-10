package com.learning.expense_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.expense_tracker.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
}
