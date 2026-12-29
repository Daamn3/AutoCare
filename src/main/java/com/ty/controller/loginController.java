
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import com.ty.entity.user;
import com.ty.service.LoginService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

@Controller
@Tag(name = "Login", description = "Login url")
public class loginController {

    @Autowired
    private LoginService service;

    @GetMapping("/login")
    @Operation(summary = "Get login page")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    @Operation(summary = "Role check")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        user u = service.login(email, password);

        if (u == null) {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }

        session.setAttribute("user", u);

        switch (u.getRole()) {
            case ADMIN:
                return "redirect:/admin/dashboard";

            case CUSTOMER:
                return "redirect:/customer/dashboard";

            case MECHANIC:
                return "redirect:/mechanic/dashboard";

            default:
                model.addAttribute("error", "Invalid user role");
                return "login";
        }
    }
}
