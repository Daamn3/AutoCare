
package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.MaintenanceSchedule;
import com.ty.service.MaintenanceScheduleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/maintenance-schedules")
@Tag(name = "Maintenance Schedule", description = "Vehicle maintenance reminder APIs")
public class MaintenanceScheduleController {

    @Autowired
    private MaintenanceScheduleService service;

    @PostMapping
    @Operation(summary = "Create a maintenance schedule")
    public MaintenanceSchedule save(@RequestBody MaintenanceSchedule schedule) {
        return service.save(schedule);
    }

    @GetMapping
    @Operation(summary = "Get all maintenance schedules")
    public List<MaintenanceSchedule> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get maintenance schedule by ID")
    public MaintenanceSchedule getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a maintenance schedule")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Maintenance schedule deleted successfully";
    }
}
