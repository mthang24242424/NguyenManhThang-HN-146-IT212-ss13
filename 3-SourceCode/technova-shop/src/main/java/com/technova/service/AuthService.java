package com.technova.service;

import com.technova.dto.JwtResponse;
import com.technova.dto.LoginRequest;
import com.technova.dto.SignUpRequest;
import com.technova.exception.BadRequestException;
import com.technova.exception.DuplicateResourceException;
import com.technova.model.ERole;
import com.technova.model.Role;
import com.technova.model.User;
import com.technova.repository.RoleRepository;
import com.technova.repository.UserRepository;
import com.technova.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public void register(SignUpRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username is already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email is already in use");
        }

        Role customerRole = roleRepository.findByName(ERole.CUSTOMER)
                .orElseThrow(() -> new BadRequestException("Default role not found"));

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .address(request.getAddress())
                .active(true)
                .roles(new HashSet<>(Set.of(customerRole)))
                .build();

        userRepository.save(user);
    }

    public JwtResponse authenticate(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findWithRolesByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("User not found"));

        String token = jwtService.generateToken(user.getUsername());
        List<String> roles = user.getRoles().stream()
                .map(role -> role.getName().name())
                .toList();

        return new JwtResponse(token, user.getUsername(), roles);
    }
}
