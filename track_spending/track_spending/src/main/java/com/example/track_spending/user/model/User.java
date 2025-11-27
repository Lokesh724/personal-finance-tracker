package com.example.track_spending.user.model;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Column(unique = true, nullable = false)
    private String phone;

    private boolean emailVerified = false;
    private boolean phoneVerified = false;

    private LocalDateTime createdAt = LocalDateTime.now();


    // OTP Fields
    private String emailOtp;
    private String phoneOtp;

    private LocalDateTime emailOtpExpiry;
    private LocalDateTime phoneOtpExpiry;
}


//✔ @Entity → creates a table
//✔ @Data → Lombok generates getters, setters
//✔ @Column(unique=true) → email & phone must be unique
//✔ createdAt = now() → automatically sets time
//✔ OTP fields → used for 2-step verification
