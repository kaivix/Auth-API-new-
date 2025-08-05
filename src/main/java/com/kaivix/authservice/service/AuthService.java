package com.kaivix.authservice.service;

import com.kaivix.authservice.dto.LoginRequest;
import com.kaivix.authservice.dto.RegisterRequest;
import com.kaivix.authservice.model.User;
import com.kaivix.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;


    public void registerUser(RegisterRequest request) {
        if(userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }
        if (!request.getPassword().equals(request.getConfirmpassword())) {
            throw new RuntimeException("Passwords do not match");
        }


        userService.create(request);
    }

    public ResponseEntity<String> login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByUsername(request.getUsername());
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = userOptional.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        var jwt = jwtService.generateToken(user);
        return ResponseEntity.ok(jwt);
    }

}
