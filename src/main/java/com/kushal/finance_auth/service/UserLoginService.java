package com.kushal.finance_auth.service;

import com.kushal.finance_auth.datatransferlogin.LoginResponse;
import com.kushal.finance_auth.model.UserLogin;
import com.kushal.finance_auth.repository.UserLoginRepository;
import com.kushal.finance_auth.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLoginService {

    @Autowired
    private UserLoginRepository userLoginRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public LoginResponse loginWithPhone(String phoneNumber, String password) {

        // Check if user exists
        UserLogin login = userLoginRepository.findByPhoneNumber(phoneNumber);
        if (login == null) {
            return new LoginResponse("User not found", null);
        }

        // Check password
        if (!login.getPassword().equals(password)) {
            return new LoginResponse("Invalid password", null);
        }

        // Generate JWT token
        String token = jwtUtil.generateToken(phoneNumber);

        return new LoginResponse("Login successful", token);
    }
}
