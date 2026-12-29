
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Role;
import com.ty.repository.UserRepository;
import com.ty.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@RequestMapping("/admin/appointments")
@Tag(name = "Admin Appointment management", description = "Admin Appointment manager")
public class AdminAppointmentController {

    @Autowired
    private AppointmentService service;
    
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @Operation(summary = "get appointments")
    public String appointments(Model model) {

        model.addAttribute("appointments", service.getAll());

        model.addAttribute("mechanics",
                userRepository.findByRole(Role.MECHANIC));

        return "admin/appointments";
    }
    @PostMapping("/assign")
    @Operation(summary = "Assign mechanic")
    public String assignMechanic(
            @RequestParam int appointmentId,
            @RequestParam int mechanicId) {

        service.assignMechanic(appointmentId, mechanicId);

        return "redirect:/admin/appointments";
    }
}
