package com.kushal.finance_auth.repository;
import com.kushal.finance_auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
// Imports JpaRepository — the powerful Spring interface for database operations.


public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    User findByPhone(String phone);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
    User findByPhone(String phone);

}
