
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Vehicle;
import com.ty.entity.user;
import com.ty.service.VehicleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

@Controller
@Tag(name = "Vehicle Controller", description = "Vehicle management APIs")
public class VehicleController {

    @Autowired
    private VehicleService service;

    @GetMapping("/customer/vehicles")
    @Operation(summary = "Get vehicles")
    public String vehicles(HttpSession session, Model model) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        model.addAttribute("vehicles",
                service.getVehicles(u.getId()));

        return "customer/vehicles";
    }

    @GetMapping("/customer/vehicles/add")
    @Operation(summary = "add vehicle")
    public String addVehicle(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        return "customer/add-vehicle";
    }

    @PostMapping("/customer/vehicles/save")
    @Operation(summary = "Save vehicle")
    public String saveVehicle(@ModelAttribute Vehicle vehicle,
                              HttpSession session) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        vehicle.setOwner(u);
        service.saveVehicle(vehicle);

        return "redirect:/customer/vehicles";
    }
    
    @PostMapping("/customer/vehicles/delete/{id}")
    @Operation(summary = "Delete Vehicle")
    public String deleteVehicle(@PathVariable Integer id,
                                HttpSession session) {

        user u = (user) session.getAttribute("user");

        if (u == null) {
            return "redirect:/login";
        }

        service.deleteVehicle(id, u.getId());

        return "redirect:/customer/vehicles";
    }
}
