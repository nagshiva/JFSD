package com.klef.controller;

import com.klef.model.User;
import com.klef.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // Show login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // Process login request (this example assumes security handles login)
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, Model model) {
        // Here you can add custom logic if needed (e.g., validation).
        // Spring Security will handle the authentication.
        return "redirect:/home";  // Change redirect as necessary
    }

    // Show signup page
    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    // Process signup request
    @PostMapping("/signup")
    public String signup(@ModelAttribute("user") User user, Model model) {
        if (userService.isUserAlreadyExists(user)) {
            model.addAttribute("error", "User already exists with this email!");
            return "signup";
        }
        userService.saveUser(user);
        return "redirect:/login";
    }
}
