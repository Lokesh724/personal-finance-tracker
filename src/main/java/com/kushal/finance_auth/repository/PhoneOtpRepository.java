package com.kushal.finance_auth.repository;

import com.kushal.finance_auth.model.PhoneOtp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PhoneOtpRepository extends JpaRepository<PhoneOtp, Long> {

    Optional<PhoneOtp> findByPhone(String phone);

    Optional<PhoneOtp> findByPhoneAndOtp(String phone, String otp);
}
