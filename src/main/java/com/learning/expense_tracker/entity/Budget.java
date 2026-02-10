package com.learning.expense_tracker.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "Category can not be null")
    private String category;

    @NotNull(message = "Amount can not be null")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "startDate Cant be null")
    private LocalDate startDate;

    @NotNull(message = "endDate can not be  null")
    private LocalDate endDate;

}
