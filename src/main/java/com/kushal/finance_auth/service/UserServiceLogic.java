package com.kushal.finance_auth.service;

import com.kushal.finance_auth.model.User;
import com.kushal.finance_auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class UserServiceLogic implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;



    // Generate 6-digit OTP
    @Override
    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // Always 6 digits
        return String.valueOf(otp);
    }

    @Override
    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        if (userRepository.existsByPhone(user.getPhone())) {
            throw new RuntimeException("Phone number already registered!");
        }

        // Check password strength
        if (!isStrongPassword(user.getPassword())) {
            throw new RuntimeException("Weak password! Must include uppercase, lowercase, digit, special character, and be at least 8 characters long.");
        }

        // Encrypt password
        String hashed = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashed);


        // Generate OTPs
        String emailOtp = generateOtp();
        String phoneOtp = generateOtp();

        user.setEmailOtp(emailOtp);
        user.setPhoneOtp(phoneOtp);

        // Set OTP expiry time (5 minutes)
        user.setEmailOtpExpiry(LocalDateTime.now().plusMinutes(5));
        user.setPhoneOtpExpiry(LocalDateTime.now().plusMinutes(5));

        // Save to database
        userRepository.save(user);

        // Debug logs
        System.out.println("Email OTP: " + emailOtp);
        System.out.println("Phone OTP: " + phoneOtp);

        return user;
    }


//verifyByOTP
    @Override
    public User verifyEmailOtp(String email, String otp) {

        // 1) Check if user exists
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found!");
        }

        // 2) Check OTP Expired or Not
        if (user.getEmailOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired!");
        }

        // 3) Check OTP matches
        if (!user.getEmailOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP!");
        }

        // 4) Set verified
        user.setEmailVerified(true);

        // (Optional) Clear OTP so it can't be reused
        user.setEmailOtp(null);
        user.setEmailOtpExpiry(null);

        // 5) Save updated user
        userRepository.save(user);

        return user;
    }


    //VerifyByPHONENO

    @Override
    public User verifyPhoneOtp(String phone, String otp) {

        // 1) Check if user exists
        User user = userRepository.findByPhone(phone);
        if (user == null) {
            throw new RuntimeException("User not found!");
        }

        // 2) Check OTP Expired or Not
        if (user.getPhoneOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired!");
        }

        // 3) Check OTP matches
        if (!user.getPhoneOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP!");
        }

        // 4) Mark phone verified
        user.setPhoneVerified(true);

        // Clear OTP after verification
        user.setPhoneOtp(null);
        user.setPhoneOtpExpiry(null);

        // 5) Save changes
        userRepository.save(user);

        return user;
    }




//strongPassword
    public boolean isStrongPassword(String password) {

        if (password.length() < 8) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        return hasUpper && hasLower && hasDigit && hasSpecial;
    }




//login logic
    @Override
    public User loginWithPhone(String phone, String password) {

        // 1. Check user exists by phone
        User user = userRepository.findByPhone(phone);

        if (user == null) {
            throw new RuntimeException("Phone number not registered!");
        }

        // 2. Check phone OTP verified
        if (!user.isPhoneVerified()) {
            throw new RuntimeException("Phone number not verified!");
        }

        // 3. Check password
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        return user;
    }

}
