package com.example.feedback.form.controllers;

import com.example.feedback.form.dto.LoginDTO;
import com.example.feedback.form.dto.UserResponseDTO;
import com.example.feedback.form.entities.Users;
import com.example.feedback.form.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    public UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(Users users){
        return userService.registerUser(users);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> loginUser(LoginDTO loginDTO){
        return userService.loginUser(loginDTO);
    }
}
