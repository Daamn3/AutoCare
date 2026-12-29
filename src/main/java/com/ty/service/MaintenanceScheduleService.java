
package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.MaintenanceSchedule;
import com.ty.repository.MaintenanceScheduleRepository;
import com.ty.repository.VehicleRepository;

@Service
public class MaintenanceScheduleService {

    @Autowired
    private MaintenanceScheduleRepository repository;

    @Autowired
    private VehicleRepository vehicleRepository;

    public MaintenanceSchedule save(MaintenanceSchedule schedule) {

        schedule.setVehicle(
            vehicleRepository.findById(
                schedule.getVehicle().getId()
            ).orElseThrow()
        );

        return repository.save(schedule);
    }

    public List<MaintenanceSchedule> getAll() {
        return repository.findAll();
    }

    public MaintenanceSchedule getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
