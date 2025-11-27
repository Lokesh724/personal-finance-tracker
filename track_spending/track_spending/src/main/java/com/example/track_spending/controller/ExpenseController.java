package com.example.track_spending.controller;

import com.example.track_spending.model.Expense;
import com.example.track_spending.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
@CrossOrigin("*")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/add")
    public String addExpense(@RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    @GetMapping("/monthly")
    public List<Expense> getMonthlyExpenses(@RequestParam Long userId,
                                            @RequestParam int year,
                                            @RequestParam int month) {
        return expenseService.getMonthlyExpenses(userId, year, month);
    }
}
