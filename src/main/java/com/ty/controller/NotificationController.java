
package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Notification;
import com.ty.service.NotificationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/notifications")
@Tag(name = "Notifications", description = "Notification management APIs")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @PostMapping
    @Operation(summary = "Create a notification")
    public Notification save(@RequestBody Notification notification) {
        return service.save(notification);
    }

    @GetMapping
    @Operation(summary = "Get all notifications")
    public List<Notification> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get notification by ID")
    public Notification getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a notification")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Notification deleted successfully";
    }
}
