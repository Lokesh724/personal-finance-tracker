package com.kushal.finance_auth.repository;

import com.kushal.finance_auth.model.EmailOtps;
import com.kushal.finance_auth.model.EmailOtps;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmailOtpRepository extends JpaRepository<EmailOtps, Long> {

    Optional<EmailOtps> findByEmail(String email);

    Optional<EmailOtps> findByEmailAndOtp(String email, String otp);
}
