package com.example.BlogApplicationProject.controller;

import com.example.BlogApplicationProject.entity.User;
import com.example.BlogApplicationProject.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/add-user")
    public String addUser(@ModelAttribute User user, @RequestParam int roleId) {
        try {
            userService.addUser(user, roleId);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
