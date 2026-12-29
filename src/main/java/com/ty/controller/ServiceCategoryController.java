package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ty.entity.ServiceCategory;
import com.ty.service.ServiceCategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/categories")
@Tag(name = "Service Category", description = "Service category management APIs")
public class ServiceCategoryController {
	
	 @Autowired
	    private ServiceCategoryService service;

	    @PostMapping
	    @Operation(summary = "Add a service category")
	    public ServiceCategory save(@RequestBody ServiceCategory category) {
	        return service.save(category);
	    }

	    @GetMapping
	    @Operation(summary = "Get all service categories")
	    public List<ServiceCategory> getAll() {
	        return service.getAll();
	    }

	    @GetMapping("/{id}")
	    @Operation(summary = "Get category by ID")
	    public ServiceCategory getById(@PathVariable int id) {
	        return service.getById(id);
	    }

	    @DeleteMapping("/{id}")
	    @Operation(summary = "Delete a service category")
	    public String delete(@PathVariable int id) {
	        service.delete(id);
	        return "Service category deleted successfully";
	    }

}
