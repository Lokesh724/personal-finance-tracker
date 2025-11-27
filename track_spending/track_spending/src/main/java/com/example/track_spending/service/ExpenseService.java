package com.example.track_spending.service;

import com.example.track_spending.dto.SpendingSummaryDTO;
import com.example.track_spending.model.Expense;
import com.example.track_spending.notification.NotificationService;
import com.example.track_spending.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private BudgetService budgetService;   // <-- add this

    public String addExpense(Expense expense) {

        expenseRepository.save(expense);

        // 1️⃣ Fetch budget
        double budget = budgetService.getBudgetAmount(
                expense.getUserId(),
                expense.getDate().getYear(),
                expense.getDate().getMonthValue()
        );

        // 2️⃣ Calculate spending
        List<Expense> expenses = getMonthlyExpenses(
                expense.getUserId(),
                expense.getDate().getYear(),
                expense.getDate().getMonthValue()
        );

        double totalSpent = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        double percent = (totalSpent / budget) * 100;

        // 3️⃣ Alerts
        if (percent >= 100) {
            notificationService.sendBudgetAlert(
                    expense.getUserId(),
                    "⚠️ You have reached 100% of your monthly budget!"
            );
        }
        else if (percent >= 80) {
            notificationService.sendBudgetAlert(
                    expense.getUserId(),
                    "⚠️ You have spent 80% of your monthly budget!"
            );
        }

        return "Expense added successfully!";
    }


    public List<Expense> getMonthlyExpenses(Long userId, int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.plusMonths(1).minusDays(1);

        return expenseRepository.findByUserIdAndDateBetween(userId, start, end);
    }

    public SpendingSummaryDTO getSpendingSummary(Long userId, int year, int month) {

        // 1️⃣ Get expenses
        List<Expense> expenses = getMonthlyExpenses(userId, year, month);

        double totalSpent = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        // 2️⃣ Get budget correctly
        double budget = budgetService.getBudgetAmount(userId, year, month);

        // 3️⃣ Prepare response
        SpendingSummaryDTO summary = new SpendingSummaryDTO();
        summary.setTotalBudget(budget);
        summary.setTotalSpent(totalSpent);
        summary.setRemaining(budget - totalSpent);
        summary.setOverspent(totalSpent > budget);

        return summary;
    }




}
