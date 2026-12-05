//package com.example.userauth.service;
//
//import com.example.userauth.entity.User;
//import com.example.userauth.repository.UserRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserService {
//
//    private final UserRepository repository;
//
//    public UserService(UserRepository repository) {
//        this.repository = repository;
//    }
//
//    public User registerUser(User user) {
//
//        if (repository.existsByUsername(user.getUsername())) {
//            throw new RuntimeException("Username already exists");
//        }
//
//        return repository.save(user);
//    }
//}

package com.example.userauth.service;

import com.example.userauth.entity.User;
import com.example.userauth.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Objects;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // 1. Register user
    public User registerUser(User user) {
        if (repository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        return repository.save(user);
    }

    // 2. Login user
    public Optional<User> login(String username, String password) {
        Optional<User> user = repository.findByUsername(username);

        if (user.isPresent() &&
                Objects.equals(user.get().getPassword(), password)) {
            return user;
        }

        return Optional.empty();
    }

    // 3. Get user by ID
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }
}