package com.kushal.finance_auth.service;

import com.kushal.finance_auth.model.User;

public interface UserService {
    User registerUser(User user);
    String generateOtp();
    User verifyEmailOtp(String email, String otp);
    User verifyPhoneOtp(String phone, String otp);
    User loginWithPhone(String phone, String password);

}
