package com.example.feedback.form.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/feedbackForm")
public class PageController {
    @GetMapping("/login")
    public String loginPage(){
        return "Login";
    }

    @GetMapping("/register")
    public String registerPage(){
        return "Register";
    }
}
