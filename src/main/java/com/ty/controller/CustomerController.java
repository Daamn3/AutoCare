package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.ty.entity.user;
import com.ty.repository.VehicleRepository;
import com.ty.service.AppointmentService;
import com.ty.service.ServiceRecordService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;

@Controller
@Tag(name = "Customer Dashboard", description = "Dashboard woth analytics")
public class CustomerController {
	
	@Autowired
	private VehicleRepository vehicleRepository;

	@Autowired
	private AppointmentService appointmentService;

	@Autowired
	private ServiceRecordService serviceRecordsService;

	@GetMapping("/customer/dashboard")
	@Operation(summary = "View customer dashboard")
	public String dashboard(HttpSession session, Model model) {

	    user u = (user) session.getAttribute("user");

	    if (u == null) {
	        return "redirect:/login";
	    }

	    var vehicles = vehicleRepository.findByOwnerId(u.getId());
	    var appointments = appointmentService.getCustomerAppointments(u.getId());
	    var services = serviceRecordsService.getCustomerServices(u.getId());

	    model.addAttribute("vehicleCount", vehicles.size());
	    model.addAttribute("appointmentCount", appointments.size());
	    long completedCount = appointments.stream()
	            .filter(a -> "COMPLETED".equals(a.getStatus()))
	            .count();

	    model.addAttribute("serviceCount", completedCount);
	    model.addAttribute("appointments", appointments);

	    return "customer/dashboard";
	}
}