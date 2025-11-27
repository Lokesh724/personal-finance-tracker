package com.example.Budget_Planning.controller;


import com.example.Budget_Planning.model.Budget;
import com.example.Budget_Planning.services.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/budget")
@CrossOrigin("*")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @PostMapping("/create")
    public String createBudget(@RequestParam Long userId,
                               @RequestParam int year,
                               @RequestParam int month,
                               @RequestParam double amount) {

        return budgetService.createOrUpdateBudget(userId, year, month, amount);
    }


    @GetMapping("/get")
    public Budget getBudget(
            @RequestParam Long userId,
            @RequestParam int year,
            @RequestParam int month) {

        return budgetService.getBudget(userId, year, month);
    }

}

