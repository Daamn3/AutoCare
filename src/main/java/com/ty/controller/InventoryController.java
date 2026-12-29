
package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ty.entity.Inventory;
import com.ty.service.InventoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/inventory")
@Tag(name = "Inventory", description = "Spare parts inventory management APIs")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @PostMapping
    @Operation(summary = "Add a spare part")
    public Inventory save(@RequestBody Inventory inventory) {
        return service.save(inventory);
    }

    @GetMapping
    @Operation(summary = "Get all spare parts")
    public List<Inventory> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get spare part by ID")
    public Inventory getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a spare part")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Spare part deleted successfully";
    }
}
