
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.ty.entity.user;
import com.ty.entity.Role;
import com.ty.repository.UserRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@Tag(name = "Registration", description = "Customer registration")
public class RegisterController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    @Operation(summary = "Open registration page")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new customer")
    public String register(@ModelAttribute user newUser, Model model) {

        if (userRepository.findByEmail(newUser.getEmail()) != null) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        newUser.setRole(Role.CUSTOMER);
        userRepository.save(newUser);
        
        return "redirect:/login";
    }
}
