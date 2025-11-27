package com.example.track_spending.service;

import org.springframework.stereotype.Service;

@Service
public class BudgetServiceImpl implements BudgetService {

    @Override
    public double getBudgetAmount(Long userId, int year, int month) {
        // TODO: Replace this with real DB call later
        return 10000; // example budget amount
    }
}
