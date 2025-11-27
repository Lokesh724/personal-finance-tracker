package com.example.track_spending.service;

public interface BudgetService {
    double getBudgetAmount(Long userId, int year, int month);
}