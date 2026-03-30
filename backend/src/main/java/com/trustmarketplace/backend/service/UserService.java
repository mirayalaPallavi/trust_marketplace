package com.trustmarketplace.backend.service;

import com.trustmarketplace.backend.config.JwtUtil;
import com.trustmarketplace.backend.dto.LoginDTO;
import com.trustmarketplace.backend.dto.UserDTO;
import com.trustmarketplace.backend.model.User;
import com.trustmarketplace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    public User registerUser(UserDTO userDTO) {

        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists!");
        }

        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setTrustScore(0.0);

        return userRepository.save(user);
    }

    // LOGIN → RETURN TOKEN
    public String loginUser(LoginDTO loginDTO) {

        User user = userRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 🔐 Generate token
        return jwtUtil.generateToken(user.getEmail());
    }
}