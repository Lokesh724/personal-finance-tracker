package com.example.track_spending.dto;

import lombok.Data;

@Data
public class SpendingSummaryDTO {

    private double totalBudget;
    private double totalSpent;
    private double remaining;
    private boolean overspent;
}
