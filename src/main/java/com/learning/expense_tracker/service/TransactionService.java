package com.learning.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.expense_tracker.entity.Transaction;
import com.learning.expense_tracker.repository.TransactionRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository repository) {
        this.transactionRepository = repository;
    }

    public Transaction createTransaction(Transaction transaction) {
        if (transaction == null) {
            log.warn("Cannot create a null transaction");
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        return java.util.Objects.requireNonNull(transactionRepository.save(transaction));
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
    }

    public void deleteTransaction(long id) {
        if (!transactionRepository.existsById(id)) {
            log.warn("Cannot delete a transaction with id: " + id);
            throw new IllegalArgumentException("Transaction not found with id: " + id);
        }
        transactionRepository.deleteById(id);
    }
}
