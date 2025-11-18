package com.kushal.finance_auth.controller;

import com.kushal.finance_auth.datatransferlogin.LoginResponse;
import com.kushal.finance_auth.service.UserLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class UserLoginController {

    @Autowired
    private UserLoginService userLoginService;

    @PostMapping("/login-phone")
    public LoginResponse loginWithPhone(@RequestParam String phoneNumber,
                                        @RequestParam String password) {
        return userLoginService.loginWithPhone(phoneNumber, password);
    }

}
