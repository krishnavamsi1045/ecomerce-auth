
package com.example.Ecomerce_AuthService.controller;

import com.example.Ecomerce_AuthService.dto.LoginRequest;
import com.example.Ecomerce_AuthService.dto.RegisterUserRequest;
import com.example.Ecomerce_AuthService.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger log =
            LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @RequestBody RegisterUserRequest request) {

        log.info("User registration request received");

        userService.register(request);

        log.info("User registration completed successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("message", "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @RequestBody LoginRequest request) {

        log.info("User login request received");

        String token = userService.login(request);

        log.info("User login completed successfully");

        return ResponseEntity.ok(
                Map.of("token", token)
        );
    }
}
