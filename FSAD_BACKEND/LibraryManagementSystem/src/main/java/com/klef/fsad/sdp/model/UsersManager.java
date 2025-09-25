package com.klef.fsad.sdp.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.sdp.repository.UserRepository;

@Service
public class UsersManager {

    @Autowired
    private UserRepository userRepository;

    public String addUser(User user) {
        // Optional: check if email already exists
        if (userRepository.findByEmailAndPassword(user.getEmail(), user.getPassword()) != null) {
            return "User already exists";
        }

        userRepository.save(user);
        return "User registered successfully";
    }

    public String validateCredentials(String email, String password) {
        User user = userRepository.findByEmailAndPassword(email, password);
        return (user != null) ? "success" : "failure";
    }
}
