package com.example.track_spending.notification;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendEmail(String to, String subject, String body) {
        System.out.println("📧 Email sent to: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + body);
    }
}
