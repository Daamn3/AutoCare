
package com.ty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ty.repository.UserRepository;
import com.ty.repository.VehicleRepository;
import com.ty.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.ty.entity.Inventory;
import com.ty.entity.Role;
import com.ty.entity.ServiceCategory;
import com.ty.entity.user;
import com.ty.repository.AppointmentRepository;
import com.ty.repository.ServiceRecordRepository;
import com.ty.repository.InventoryRepository;
import com.ty.repository.ServiceCategoryRepository;

@Controller
@Tag(name = "Admin Controller", description = "Admin management APIs")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private ServiceRecordRepository serviceRecordsRepository;

    @Autowired
    private InventoryRepository inventoryRepository;
    
    @Autowired
    private ServiceCategoryRepository categoryRepository;
    
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/admin/dashboard")
    @Operation(summary = "Stat cards")
    public String dashboard(Model model) {

        model.addAttribute("users", userRepository.count());
        model.addAttribute("vehicles", vehicleRepository.count());
        model.addAttribute("appointments", appointmentRepository.count());
        model.addAttribute("services", serviceRecordsRepository.count());
        model.addAttribute("parts", inventoryRepository.count());

        return "admin/dashboard";
        
        
    }
    
    @GetMapping("/admin/users")
    @Operation(summary = "View all registered users")
    public String users(Model model) {

        model.addAttribute("userList", userRepository.findAll());

        return "admin/users";
    }
    
    @GetMapping("/admin/vehicles")
    @Operation(summary = "View all registered vehicles")
    public String vehicles(Model model) {

        model.addAttribute("vehicleList", vehicleRepository.findAll());

        return "admin/vehicles";
    }
    
    @GetMapping("/admin/services")
    @Operation(summary = "View all service categories")
    public String services(Model model) {
        model.addAttribute("serviceList", categoryRepository.findAll());
        model.addAttribute("category", new ServiceCategory());
        return "admin/services";
    }

    @PostMapping("/admin/services/save")
    @Operation(summary = "Add or update a service category")
    public String saveService(@ModelAttribute ServiceCategory category) {
        categoryRepository.save(category);
        return "redirect:/admin/services";
    }

    @PostMapping("/admin/services/delete/{id}")
    @Operation(summary = "Delete a service category")
    public String deleteService(@PathVariable Integer id) {
        categoryRepository.deleteById(id);
        return "redirect:/admin/services";
    }
    
    @GetMapping("/admin/inventory")
    @Operation(summary = "View spare parts inventory")
    public String inventory(Model model) {
        model.addAttribute("inventoryList", inventoryRepository.findAll());
        model.addAttribute("part", new Inventory());
        return "admin/inventory";
    }

    @PostMapping("/admin/inventory/save")
    @Operation(summary = "Add spare part to inventory")
    public String savePart(@ModelAttribute Inventory part) {
        inventoryRepository.save(part);
        return "redirect:/admin/inventory";
    }

    @PostMapping("/admin/inventory/delete/{id}")
    @Operation(summary = "Delete spare part")
    public String deletePart(@PathVariable Integer id) {
        inventoryRepository.deleteById(id);
        return "redirect:/admin/inventory";
    }

    @PostMapping("/admin/inventory/update-stock")
    @Operation(summary = "Update spare part stock")
    public String updateStock(
            @RequestParam Integer id,
            @RequestParam Integer quantity) {

        Inventory part = inventoryRepository.findById(id).orElseThrow();
        part.setQuantityInStock(quantity);
        inventoryRepository.save(part);

        return "redirect:/admin/inventory";
    }
    

@GetMapping("/admin/mechanics")
@Operation(summary = "View and manage mechanics")
public String mechanics(Model model) {
    model.addAttribute("mechanics",
            userRepository.findByRole(Role.MECHANIC));
    model.addAttribute("mechanic", new user());
    return "admin/mechanics";
}

@PostMapping("/admin/mechanics/save")
@Operation(summary = "Create a mechanic account")
public String saveMechanic(@ModelAttribute user mechanic,
                           RedirectAttributes redirectAttributes) {

    if (userRepository.findByEmail(mechanic.getEmail()) != null) {
        redirectAttributes.addFlashAttribute(
            "error", "Email already registered");
        return "redirect:/admin/mechanics";
    }

    mechanic.setPassword(passwordEncoder.encode(mechanic.getPassword()));
    mechanic.setRole(Role.MECHANIC);

    userRepository.save(mechanic);

    redirectAttributes.addFlashAttribute(
        "success", "Mechanic created successfully");

    return "redirect:/admin/mechanics";
}

@PostMapping("/admin/mechanics/delete/{id}")
@Operation(summary = "Delete a mechanic account")
public String deleteMechanic(@PathVariable Integer id,
                             RedirectAttributes redirectAttributes) {

    user mechanic = userRepository.findById(id).orElseThrow();

    if (mechanic.getRole() == Role.MECHANIC) {

        boolean deleted = appointmentService.deleteMechanic(id);

        if (deleted) {
            redirectAttributes.addFlashAttribute(
                "success", "Mechanic deleted successfully");
        } else {
            redirectAttributes.addFlashAttribute(
                "error", "Cannot delete mechanic with active jobs");
        }
    }

    return "redirect:/admin/mechanics";
}  
 
}
