package com.example.track_spending.notification;
import com.example.track_spending.user.repository.UserRepository;
import com.example.track_spending.user.model.User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void sendBudgetAlert(Long userId, String message) {

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) return;

        // send email
        emailService.sendEmail(
                user.getEmail(),
                "Budget Alert",
                message
        );

        // send SMS
        smsService.sendSms(
                user.getPhone(),
                message
        );
    }
}
