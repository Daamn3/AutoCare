package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Appointment;
import com.ty.entity.ServiceCategory;
import com.ty.entity.Vehicle;
import com.ty.entity.user;
import com.ty.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.ty.repository.VehicleRepository;
import com.ty.repository.ServiceCategoryRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customer/appointments")
@Tag(name = "Appointment Controller", description = "Appointment management APIs")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ServiceCategoryRepository categoryRepository;

    @GetMapping
    @Operation(summary = "get customer appointments")
    public String appointments(HttpSession session, Model model) {
        user u = (user) session.getAttribute("user");

        if (u == null) return "redirect:/login";

        model.addAttribute("appointments",
                service.getCustomerAppointments(u.getId()));

        return "customer/appointments";
    }

    @GetMapping("/book")
    @Operation(summary = "Book appointments")
    public String bookingForm(HttpSession session, Model model) {
        user u = (user) session.getAttribute("user");

        if (u == null) return "redirect:/login";

        model.addAttribute("vehicles", vehicleRepository.findByOwnerId(u.getId()));
        model.addAttribute("categories", categoryRepository.findAll());
        Appointment appointment = new Appointment();
        appointment.setVehicle(new Vehicle());
        appointment.setServiceCategory(new ServiceCategory());

        model.addAttribute("appointment", appointment);

        return "customer/book-appointment";
    }

    @PostMapping("/save")
    @Operation(summary = "Save Apppintments")
    public String saveAppointment(@ModelAttribute Appointment appointment,
                                  HttpSession session) {
        user u = (user) session.getAttribute("user");

        if (u == null) return "redirect:/login";

        appointment.setCustomer(u);
        service.save(appointment);

        return "redirect:/customer/appointments";
    }
}