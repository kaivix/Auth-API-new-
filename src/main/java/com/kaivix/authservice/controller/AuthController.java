package com.kaivix.authservice.controller;

import com.kaivix.authservice.dto.LoginRequest;
import com.kaivix.authservice.dto.RegisterRequest;
import com.kaivix.authservice.service.AuthService;
import com.kaivix.authservice.service.JWTService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin
@RestController
@RequestMapping("apiv1/auth/")
public class AuthController {

    private final AuthService authService;
    private final JWTService jwtService;

    AuthController(AuthService authService, JWTService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity RegisterUser(@RequestBody RegisterRequest registerRequest) {
        authService.registerUser(registerRequest);
        jwtService.generateToken();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public void LoginUser(@RequestBody LoginRequest loginRequest) {
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();
        authService.login(email, password);
    }
}
