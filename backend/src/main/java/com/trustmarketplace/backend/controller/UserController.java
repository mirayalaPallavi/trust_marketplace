package com.trustmarketplace.backend.controller;

import com.trustmarketplace.backend.dto.LoginDTO;
import com.trustmarketplace.backend.dto.UserDTO;
import com.trustmarketplace.backend.model.User;
import com.trustmarketplace.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody UserDTO userDTO) {
        return userService.registerUser(userDTO);
    }

    // LOGIN → RETURNS TOKEN
    @PostMapping("/login")
    public String login(@RequestBody LoginDTO loginDTO) {
        return userService.loginUser(loginDTO);
    }
}