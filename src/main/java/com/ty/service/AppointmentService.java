package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.Appointment;
import com.ty.entity.Role;
import com.ty.entity.user;
import com.ty.repository.AppointmentRepository;
import com.ty.repository.ServiceCategoryRepository;
import com.ty.repository.UserRepository;
import com.ty.repository.VehicleRepository;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.transaction.Transactional;

@Service
public class AppointmentService {
	@Autowired
    private AppointmentRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ServiceCategoryRepository categoryRepository;
    
    @Autowired
    private ServiceRecordService serviceRecordService;

    public Appointment save(Appointment appointment) {

        appointment.setCustomer(
            userRepository.findById(appointment.getCustomer().getId()).orElseThrow()
        );

        appointment.setVehicle(
            vehicleRepository.findById(appointment.getVehicle().getId()).orElseThrow()
        );

        appointment.setServiceCategory(
            categoryRepository.findById(appointment.getServiceCategory().getId()).orElseThrow()
        );

        appointment.setStatus("PENDING");
        return repository.save(appointment);
    }

    public List<Appointment> getAll() {
        return repository.findAll();
    }

    public Appointment getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
    
    public List<Appointment> getCustomerAppointments(Integer customerId) {
        return repository.findByCustomerId(customerId);
    }

    public List<Appointment> getPendingAppointments() {
        return repository.findByStatus("CONFIRMED");
    }
    
    public void assignMechanic(int appointmentId, int mechanicId) {

        Appointment appointment = repository.findById(appointmentId)
                .orElseThrow();

        if ((! "CONFIRMED".equals(appointment.getStatus())
                && ! "PENDING".equals(appointment.getStatus()))
                || appointment.getMechanic() != null) {
            return;
        }

        user mechanic = userRepository.findById(mechanicId)
                .orElseThrow();

        if (mechanic.getRole() != Role.MECHANIC) {
            return;
        }

        appointment.setMechanic(mechanic);
        appointment.setStatus("ASSIGNED");

        repository.save(appointment);
    }
    
    public List<Appointment> getMechanicAppointments(Integer mechanicId) {
        return repository.findByMechanic_Id(mechanicId);
    }
    
    public void updateStatus(int appointmentId, String status) {

        Appointment appointment = repository.findById(appointmentId)
                .orElseThrow();

        appointment.setStatus(status);

        Appointment updated = repository.save(appointment);

        if ("COMPLETED".equals(status)) {
            serviceRecordService.createFromAppointment(updated);
        }
    }
    
    public List<Appointment> getMechanicHistory(Integer mechanicId) {
        return repository.findByMechanic_IdAndStatus(
                mechanicId, "COMPLETED");
    }
    
    public long getMechanicJobCount(Integer mechanicId, String status) {
        return repository.countByMechanic_IdAndStatus(mechanicId, status);
    }
    
    @Transactional
    
    public boolean deleteMechanic(Integer mechanicId) {

        List<Appointment> appointments =
                repository.findByMechanic_Id(mechanicId);

        boolean hasActiveJobs = appointments.stream()
                .anyMatch(a -> !"COMPLETED".equals(a.getStatus())
                        && !"CANCELLED".equals(a.getStatus()));

        if (hasActiveJobs) {
            return false;
        }

        for (Appointment a : appointments) {
            a.setMechanic(null);
            repository.save(a);
        }

        user mechanic = userRepository.findById(mechanicId).orElseThrow();
        userRepository.delete(mechanic);

        return true;
    }
}
