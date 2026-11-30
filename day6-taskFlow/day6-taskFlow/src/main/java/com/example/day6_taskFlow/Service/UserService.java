package com.example.day6_taskFlow.Service;

import com.example.day6_taskFlow.Repository.UserRepository;
import com.example.day6_taskFlow.Model.User;
import com.example.day6_taskFlow.Repository.UserRepository;

import com.example.day6_taskFlow.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();


    public String registerUser(User user) {

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // Encrypt password
        String encryptedPassword =
                passwordEncoder.encode(user.getPassword());

        user.setPassword(encryptedPassword);


        userRepository.save(user);
        return "registered successfully";
    }

    // User Login
    public String loginUser(String email, String password) {

        Optional<User> userOptional =
                userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return "User not found";
        }

        User user = userOptional.get();

        if (passwordEncoder.matches(password, user.getPassword())) {

            String token = jwtUtil.generateToken(email);

            return token;
        }

        return "Invalid password";
    }
}