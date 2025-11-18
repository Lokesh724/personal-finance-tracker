package com.kushal.finance_auth.service;

import com.kushal.finance_auth.model.EmailOtps;
import com.kushal.finance_auth.model.EmailOtps;
import com.kushal.finance_auth.model.PhoneOtp;
import com.kushal.finance_auth.model.OtpVerification;
import com.kushal.finance_auth.repository.EmailOtpRepository;
import com.kushal.finance_auth.repository.PhoneOtpRepository;
import com.kushal.finance_auth.repository.OtpVerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private EmailOtpRepository emailOtpRepository;

    @Autowired
    private PhoneOtpRepository phoneOtpRepository;

    @Autowired
    private OtpVerificationRepository otpVerificationRepository;

    private String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    // ---------------------------------------------------------
    // 1) Store EMAIL OTP in all THREE tables
    // ---------------------------------------------------------
    public String generateEmailOtp(String email) {

        String otp = generateOtp();
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

        // Save in email_otp table
        EmailOtps emailOtp = new EmailOtps();
        emailOtp.setEmail(email);
        emailOtp.setOtp(otp);
        emailOtp.setExpiry(expiry);
        emailOtpRepository.save(emailOtp);

        // Save in otp_verification table
        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setIdentifier(email);
        otpVerification.setOtpType("EMAIL");
        otpVerification.setOtp(otp);
        otpVerification.setExpiry(expiry);
        otpVerificationRepository.save(otpVerification);

        return otp;
    }

    // ---------------------------------------------------------
    // 2) Store PHONE OTP in all THREE tables
    // ---------------------------------------------------------
    public String generatePhoneOtp(String phone) {

        String otp = generateOtp();
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

        // Save in phone_otp table
        PhoneOtp phoneOtp = new PhoneOtp();
        phoneOtp.setPhone(phone);
        phoneOtp.setOtp(otp);
        phoneOtp.setExpiry(expiry);
        phoneOtpRepository.save(phoneOtp);

        // Save in otp_verification table
        OtpVerification otpVerification = new OtpVerification();
        otpVerification.setIdentifier(phone);
        otpVerification.setOtpType("PHONE");
        otpVerification.setOtp(otp);
        otpVerification.setExpiry(expiry);
        otpVerificationRepository.save(otpVerification);

        return otp;
    }
}
