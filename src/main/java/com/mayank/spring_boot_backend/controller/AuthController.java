package com.mayank.spring_boot_backend.controller;

import com.mayank.spring_boot_backend.dto.AuthResponseDto;
import com.mayank.spring_boot_backend.dto.LoginDto;
import com.mayank.spring_boot_backend.dto.SignupDto;
import com.mayank.spring_boot_backend.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;
    private com.mayank.spring_boot_backend.repository.UserRepository userRepository;

    public AuthController(AuthService authService, com.mayank.spring_boot_backend.repository.UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    // Build Login REST API
    @PostMapping(value = {"/login", "/signin"})
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginDto loginDto){
        String token = authService.login(loginDto);

        AuthResponseDto authResponseDto = new AuthResponseDto(token);

        return ResponseEntity.ok(authResponseDto);
    }

    // Build Signup REST API
    @PostMapping(value = {"/signup", "/register"})
    public ResponseEntity<String> signup(@RequestBody SignupDto signupDto){
        String response = authService.signup(signupDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @org.springframework.web.bind.annotation.GetMapping("/me")
    public ResponseEntity<java.util.Map<String, Object>> getCurrentUser(org.springframework.security.core.Authentication authentication) {
        if (authentication == null || authentication instanceof org.springframework.security.authentication.AnonymousAuthenticationToken) {
            return ResponseEntity.status(org.springframework.http.HttpStatus.UNAUTHORIZED).build();
        }
        String email = authentication.getName();
        com.mayank.spring_boot_backend.entity.User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("id", user.getId());
        response.put("name", user.getName());
        response.put("email", user.getEmail());
        return ResponseEntity.ok(response);
    }
}
