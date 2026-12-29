
package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.ServiceTask;
import com.ty.service.ServiceTaskService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/service-tasks")
@Tag(name = "Service Tasks", description = "Service task management APIs")
public class ServiceTaskController {

    @Autowired
    private ServiceTaskService service;

    @PostMapping
    @Operation(summary = "Create a service task")
    public ServiceTask save(@RequestBody ServiceTask task) {
        return service.save(task);
    }

    @GetMapping
    @Operation(summary = "Get all service tasks")
    public List<ServiceTask> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get service task by ID")
    public ServiceTask getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a service task")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Service task deleted successfully";
    }
}
