
package com.example.userauth.controller;

import com.example.userauth.entity.User;
import com.example.userauth.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Authentication", description = "User registration and login APIs")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // 1. Register
    @PostMapping("/register")
    @Operation(summary = "Register a new user",
            description = "Creates a new user account")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User registered successfully"),
            @ApiResponse(responseCode = "409", description = "Username already exists")
    })
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            User savedUser = service.registerUser(user);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "id", savedUser.getId(),
                            "username", savedUser.getUsername(),
                            "message", "User registered successfully"
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    Map.of("message", e.getMessage())
            );
        }
    }

    // 2. Login
    @PostMapping("/login")
    @Operation(summary = "Login user",
            description = "Authenticates a user using username and password")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(responseCode = "401", description = "Invalid username or password")
    })
    public ResponseEntity<?> login(@RequestBody User user) {

        return service.login(user.getUsername(), user.getPassword())
                .<ResponseEntity<?>>map(foundUser ->
                        ResponseEntity.ok(
                                Map.of(
                                        "id", foundUser.getId(),
                                        "username", foundUser.getUsername(),
                                        "message", "Login successful"
                                )
                        )
                )
                .orElseGet(() ->
                        ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                                Map.of("message", "Invalid username or password")
                        )
                );
    }

    // 3. Get user by ID
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID",
            description = "Retrieves user details using the user's ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<?> getUser(@PathVariable Long id) {

        return service.getUserById(id)
                .<ResponseEntity<?>>map(foundUser ->
                        ResponseEntity.ok(
                                Map.of(
                                        "id", foundUser.getId(),
                                        "username", foundUser.getUsername()
                                )
                        )
                )
                .orElseGet(() ->
                        ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                                Map.of("message", "User not found")
                        )
                );
    }
}
