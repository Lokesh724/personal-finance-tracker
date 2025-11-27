package com.example.track_spending.notification;

public interface NotificationService {
    void sendBudgetAlert(Long userId, String message);
}
