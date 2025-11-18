package com.kushal.finance_auth.repository;

import com.kushal.finance_auth.model.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {

    Optional<OtpVerification> findByIdentifierAndOtpType(String identifier, String otpType);

    Optional<OtpVerification> findByIdentifierAndOtp(String identifier, String otp);

    List<OtpVerification> findByOtpType(String otpType);
}
