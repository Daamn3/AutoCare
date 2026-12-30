
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ty.entity.user;
import com.ty.service.AppointmentService;

import jakarta.servlet.http.HttpSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Controller
@RequestMapping("/mechanic")
@Tag(name = "Mechanic", description = "Mechanic job management")
public class MechanicController {

    @Autowired
    private AppointmentService service;
    
    @GetMapping("/dashboard")
    @Operation(summary = "View mechanic dashboard")
    public String dashboard(HttpSession session, Model model) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        Integer id = u.getId();

        model.addAttribute("assigned",
                service.getMechanicJobCount(id, "ASSIGNED"));

        model.addAttribute("inProgress",
                service.getMechanicJobCount(id, "IN_PROGRESS"));

        model.addAttribute("completed",
                service.getMechanicJobCount(id, "COMPLETED"));
        
        model.addAttribute("recentJobs",
                service.getMechanicAppointments(id));

        return "mechanic/dashboard";
    }

    @GetMapping("/jobs")
    @Operation(summary = "View assigned mechanic jobs")
    public String jobs(HttpSession session, Model model) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        model.addAttribute("appointments",
                service.getMechanicAppointments(u.getId()));

        return "mechanic/jobs";
    }
    @PostMapping("/update-status")
    @Operation(summary = "Update assigned job status")
    public String updateStatus(
            @RequestParam int appointmentId,
            @RequestParam String status,
            HttpSession session) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        service.updateStatus(appointmentId, status);

        return "redirect:/mechanic/jobs";
    }
    
    @GetMapping("/history")
    @Operation(summary = "View completed mechanic jobs")
    public String history(HttpSession session, Model model) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        model.addAttribute("appointments",
                service.getMechanicHistory(u.getId()));

        return "mechanic/history";
    }
    
}
