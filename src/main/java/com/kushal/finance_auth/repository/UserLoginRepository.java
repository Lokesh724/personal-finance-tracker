package com.kushal.finance_auth.repository;

import com.kushal.finance_auth.model.UserLogin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserLoginRepository extends JpaRepository<UserLogin, Long> {
    UserLogin findByPhoneNumber(String phoneNumber);
}
