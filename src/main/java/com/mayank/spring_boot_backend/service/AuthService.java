package com.mayank.spring_boot_backend.service;

import com.mayank.spring_boot_backend.dto.LoginDto;
import com.mayank.spring_boot_backend.dto.SignupDto;

public interface AuthService {
    String login(LoginDto loginDto);
    String signup(SignupDto signupDto);
}
