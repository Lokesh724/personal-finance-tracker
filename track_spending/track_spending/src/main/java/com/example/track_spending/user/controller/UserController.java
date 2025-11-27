package com.example.track_spending.user.controller;

import com.example.track_spending.user.model.User;
import com.example.track_spending.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")   // Base URL
@CrossOrigin("*")             // Allow frontend (HTML/JS) to call API
public class UserController {

    @Autowired
    private UserService userService;

    // -----------------------------
    // 1) User Registration API
    // -----------------------------
    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        userService.registerUser(user);  // Call service method
        return "User registered successfully!";
    }
    //emailVerify
    @PostMapping("/verify-email-otp")
    public String verifyEmailOtp(@RequestParam String email,
                                 @RequestParam String otp) {

        userService.verifyEmailOtp(email, otp);
        return "Email Verified Successfully!";
    }

    //phoneVerify
    @PostMapping("/verify-phone-otp")
    public String verifyPhoneOtp(@RequestParam String phone,
                                 @RequestParam String otp) {

        userService.verifyPhoneOtp(phone, otp);
        return "Phone Verified Successfully!";
    }

    //login API
    @PostMapping("/login-phone")
    public String loginWithPhone(
            @RequestParam String phone,
            @RequestParam String password) {

        userService.loginWithPhone(phone, password);
        return "Login Successful!";
    }

}
