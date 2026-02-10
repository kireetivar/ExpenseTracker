package com.learning.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.expense_tracker.entity.Budget;
import com.learning.expense_tracker.repository.BudgetRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BudgetService {
    public final BudgetRepository budgetRepository;

    public BudgetService(BudgetRepository budgetRepository) {
        this.budgetRepository = budgetRepository;
    }

    public Budget createBudget(Budget budget) {
        if(budget == null) {
            log.warn("Error while saving budget Budget can be null");
            throw new IllegalArgumentException("Budget can be null");
        }
        return budgetRepository.save(budget);
    }

    public void deleteBudget(long id) {
        if(!budgetRepository.existsById(id)) {
            log.warn("Cannot delete budget with id: " + id);
            throw new IllegalArgumentException("Budget not found with id : " + id);
        }
        budgetRepository.deleteById(id);
    }

    public Budget getBudget(long id) {
        return budgetRepository.findById(id).orElseThrow(() -> new RuntimeException("Budget not found with id: " + id));
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public Budget updateBudget(long id, Budget budget) {
        if(!budgetRepository.existsById(id)) {
            log.warn("Cannot update budget with id: " + id);
            throw new IllegalArgumentException("Budget not found with id : " + id);
        }
        Budget existingBudget = budgetRepository.findById(id).get();
        existingBudget.setAmount(budget.getAmount());
        existingBudget.setCategory(budget.getCategory());
        existingBudget.setStartDate(budget.getStartDate());
        existingBudget.setEndDate(budget.getEndDate());
        return budgetRepository.save(existingBudget);
    }
}
