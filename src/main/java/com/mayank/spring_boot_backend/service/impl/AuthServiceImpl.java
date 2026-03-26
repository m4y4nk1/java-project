package com.mayank.spring_boot_backend.service.impl;

import com.mayank.spring_boot_backend.dto.LoginDto;
import com.mayank.spring_boot_backend.dto.SignupDto;
import com.mayank.spring_boot_backend.entity.User;
import com.mayank.spring_boot_backend.exception.BadRequestException;
import com.mayank.spring_boot_backend.repository.UserRepository;
import com.mayank.spring_boot_backend.security.JwtTokenProvider;
import com.mayank.spring_boot_backend.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private AuthenticationManager authenticationManager;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JwtTokenProvider jwtTokenProvider;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtTokenProvider jwtTokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getEmail(), loginDto.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtTokenProvider.generateToken(authentication);

        return token;
    }

    @Override
    public String signup(SignupDto signupDto) {

        // add check for email exists in database
        if(userRepository.existsByEmail(signupDto.getEmail())){
            throw new BadRequestException("Email is already registered!");
        }

        User user = new User();
        user.setName(signupDto.getName());
        user.setEmail(signupDto.getEmail());
        user.setPassword(passwordEncoder.encode(signupDto.getPassword()));

        userRepository.save(user);

        return "User registered successfully!";
    }
}
