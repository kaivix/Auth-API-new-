package com.kaivix.authservice.controller;

import com.kaivix.authservice.dto.LoginRequest;
import com.kaivix.authservice.dto.RegisterRequest;
import com.kaivix.authservice.service.AuthService;
import com.kaivix.authservice.service.JWTService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin
@RestController
@RequestMapping("apiv1/auth/")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
    private final JWTService jwtService;


    @PostMapping("/register")
    public ResponseEntity<String> RegisterUser(@RequestBody RegisterRequest registerRequest) {
        log.info("Register request: {}", registerRequest);
         authService.registerUser(registerRequest);
         return ResponseEntity.ok("Success registration!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> LoginUser(@RequestBody LoginRequest loginRequest) {

        return authService.login(loginRequest);
    }
}
