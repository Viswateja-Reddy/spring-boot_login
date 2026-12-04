package com.example.userauth.controller;

import com.example.userauth.entity.User;
import com.example.userauth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/signin")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = service.registerUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
}