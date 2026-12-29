package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.Vehicle;
import com.ty.repository.VehicleRepository;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository repository;

    public Vehicle saveVehicle(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public List<Vehicle> getVehicles(Integer ownerId) {
        return repository.findByOwnerId(ownerId);
    }
    
    public void deleteVehicle(Integer vehicleId, Integer ownerId) {

        Vehicle vehicle = repository.findByIdAndOwnerId(vehicleId, ownerId);

        if (vehicle != null) {
            repository.delete(vehicle);
        }
    }
}