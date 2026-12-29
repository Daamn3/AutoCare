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

import com.ty.entity.ServiceRecords;
import com.ty.service.ServiceRecordService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/service-records")
@Tag(name = "Service Records", description = "Vehicle service record management APIs")
public class ServiceRecordsController {
	
	@Autowired
    private ServiceRecordService service;

    @PostMapping
    @Operation(summary = "Create a service record")
    public ServiceRecords save(@RequestBody ServiceRecords record) {
        return service.save(record);
    }

    @GetMapping
    @Operation(summary = "Get all service records")
    public List<ServiceRecords> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get service record by ID")
    public ServiceRecords getById(@PathVariable int id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a service record")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Service record deleted successfully";
    }

}
