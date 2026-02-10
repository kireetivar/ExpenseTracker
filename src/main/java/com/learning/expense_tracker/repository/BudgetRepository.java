package com.learning.expense_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.expense_tracker.entity.Budget;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

}
