package com.kaivix.authservice.service;

import com.kaivix.authservice.dto.RegisterRequest;
import com.kaivix.authservice.model.Role;
import com.kaivix.authservice.model.User;
import com.kaivix.authservice.repository.RoleRepository;
import com.kaivix.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public void save(User user) {
        userRepository.save(user);
    }

    public void create(RegisterRequest request) {
        if (request.getPassword().equals(request.getConfirmpassword())) {
            Role role = roleRepository.findRoleByName("USER");
            User user = User.builder()
                    .nickname(request.getNickname())
                    .username(request.getUsername())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .email(request.getEmail())
                    .role(role)
                    .build();
            save(user);
        }
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }


}
