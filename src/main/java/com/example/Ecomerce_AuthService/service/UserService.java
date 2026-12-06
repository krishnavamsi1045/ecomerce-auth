package com.example.Ecomerce_AuthService.service;

import com.example.Ecomerce_AuthService.dto.LoginRequest;
import com.example.Ecomerce_AuthService.dto.RegisterUserRequest;
import com.example.Ecomerce_AuthService.model.Role;
import com.example.Ecomerce_AuthService.model.User;
import com.example.Ecomerce_AuthService.repositary.RoleRepositary;
import com.example.Ecomerce_AuthService.repositary.UserRepositary;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService {

    private static  final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepositary userRepositary;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepositary roleRepositary;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(UserRepositary userRepositary,PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       RoleRepositary roleRepositary,AuthenticationManager authenticationManager){
        this.userRepositary = userRepositary;
        this.passwordEncoder = passwordEncoder;
        this.roleRepositary = roleRepositary;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }



    @Transactional
    public void register(RegisterUserRequest userRequest) {

        if (userRequest == null ||
                userRequest.getEmail() == null ||
                userRequest.getEmail().isBlank() ||
                userRequest.getPassword() == null ||
                userRequest.getPassword().isBlank()) {

            log.warn("Registration rejected: invalid request data");
            throw new IllegalArgumentException("Invalid registration data");
        }

        String email = userRequest.getEmail()
                .trim()
                .toLowerCase();

        if (userRepositary.existsByEmail(email)) {
            log.warn("Registration rejected: email already exists");
            throw new IllegalArgumentException("Email already registered");
        }

        User user = new User();

        user.setEmail(email);

        user.setHashedPassword(
                passwordEncoder.encode(userRequest.getPassword())
        );

        Role userRole = roleRepositary.findByName("USER")
                .orElseThrow(() -> {
                    log.error("Default user role does not exist");
                    return new IllegalStateException(
                            "Default user role is not configured"
                    );
                });

        user.setRole(userRole);

        Instant now = Instant.now();

        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        userRepositary.save(user);

        log.info("User registered successfully");
    }


    @Transactional

    public String login(LoginRequest request) {

        if (request == null ||
                request.getEmail() == null ||
                request.getEmail().isBlank() ||
                request.getPassword() == null ||
                request.getPassword().isBlank()) {

            log.warn("Invalid login request");
            throw new IllegalArgumentException("Invalid login request");
        }

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail().trim().toLowerCase(),
                        request.getPassword()
                )
        );

        String role = auth.getAuthorities()
                .iterator()
                .next()
                .getAuthority()
                .replace("ROLE_", "");

        String token = jwtService.generateToken(
                request.getEmail().trim().toLowerCase(),
                role
        );

        log.info("User authenticated and JWT generated successfully");

        return token;
    }


}
