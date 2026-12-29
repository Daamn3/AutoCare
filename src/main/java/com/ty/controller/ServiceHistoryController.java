
package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.ServiceHistory;
import com.ty.service.ServiceHistoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/service-history")
@Tag(name = "Service History", description = "Service status history management APIs")
public class ServiceHistoryController {

    @Autowired
    private ServiceHistoryService service;

    @PostMapping
    @Operation(summary = "Create service history")
    public ServiceHistory save(@RequestBody ServiceHistory history) {
        return service.save(history);
    }

    @GetMapping
    @Operation(summary = "Get all service history")
    public List<ServiceHistory> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get service history by ID")
    public ServiceHistory getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete service history")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Service history deleted successfully";
    }
}
