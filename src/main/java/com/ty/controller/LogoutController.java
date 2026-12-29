
package com.ty.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

@Controller
@Tag(name = "Logout", description = "Logut url")
public class LogoutController {

    @GetMapping("/logout")
    @Operation(summary = "Logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
