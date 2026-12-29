
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ty.entity.user;
import com.ty.service.ServiceRecordService;

import jakarta.servlet.http.HttpSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@RequestMapping("/customer/services")
@Tag(name = "Customer Services", description = "View customer service history")
public class CustomerServiceController {

    @Autowired
    private ServiceRecordService service;

    @GetMapping
    @Operation(summary = "View customer service history")
    public String services(HttpSession session, Model model) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        model.addAttribute("services",
                service.getCustomerServices(u.getId()));

        return "customer/services";
    }
}
