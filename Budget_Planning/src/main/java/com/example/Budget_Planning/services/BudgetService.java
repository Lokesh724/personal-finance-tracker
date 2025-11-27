package com.example.Budget_Planning.services;

import com.example.Budget_Planning.model.Budget;
import com.example.Budget_Planning.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public String createOrUpdateBudget(Long userId, int year, int month, double amount) {

        Budget budget = budgetRepository
                .findByUserIdAndYearAndMonth(userId, year, month)
                .orElse(new Budget());

        budget.setUserId(userId);
        budget.setYear(year);
        budget.setMonth(month);
        budget.setAmount(amount);

        budgetRepository.save(budget);

        return "Budget saved successfully!";
    }



    public Budget getBudget(Long userId, int year, int month) {
        return budgetRepository
                .findByUserIdAndYearAndMonth(userId, year, month)
                .orElse(null);
    }

}

