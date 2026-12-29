package com.ty.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ty.entity.Appointment;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Integer> {

    List<Appointment> findByCustomerId(Integer customerId);

    List<Appointment> findByStatus(String status);
    
    List<Appointment> findByMechanic_Id(Integer mechanicId);
    
    List<Appointment> findByMechanic_IdAndStatus(
            Integer mechanicId, String status);
    
    long countByMechanic_IdAndStatus(Integer mechanicId, String status);
}