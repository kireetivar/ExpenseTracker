package com.learning.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.expense_tracker.entity.Budget;
import com.learning.expense_tracker.repository.BudgetRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BudgetService {
    private final BudgetRepository budgetRepository;

    public BudgetService(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }

    public Budget createBudget(Budget budget) {
        if(budget == null) {
            log.warn("Error while saving budget Budget cannot be null");
            throw new IllegalArgumentException("Budget cannot be null");
        }
        return budgetRepository.save(budget);
    }

    public void deleteBudget(Long id) {
        if(!budgetRepository.existsById(id)) {
            log.warn("Cannot delete budget with id: {}", id);
            throw new IllegalArgumentException("Budget not found with id : " + id);
        }
        budgetRepository.deleteById(id);
    }

    public Budget getBudget(Long id) {
        return budgetRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Budget not found with id: " + id));
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public Budget updateBudget(Long id, Budget budget) {
        var existingBudget = budgetRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Budget not found with id: " + id));
        existingBudget.setAmount(budget.getAmount());
        existingBudget.setCategory(budget.getCategory());
        existingBudget.setStartDate(budget.getStartDate());
        existingBudget.setEndDate(budget.getEndDate());
        return budgetRepository.save(existingBudget);
    }
}
