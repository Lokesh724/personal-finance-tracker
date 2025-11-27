package com.example.track_spending.user.service;


import com.example.track_spending.user.model.User;

public interface UserService {
    User registerUser(User user);
    String generateOtp();
    User verifyEmailOtp(String email, String otp);
    User verifyPhoneOtp(String phone, String otp);
    User loginWithPhone(String phone, String password);

}

