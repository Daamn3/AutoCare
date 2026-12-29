package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.ServiceRecords;
import com.ty.repository.AppointmentRepository;
import com.ty.repository.ServiceRecordRepository;
import com.ty.repository.UserRepository;

@Service
public class ServiceRecordService {

	@Autowired
    private ServiceRecordRepository repository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private UserRepository userRepository;

    public ServiceRecords save(ServiceRecords record) {

        record.setAppointment(
            appointmentRepository.findById(record.getAppointment().getId()).orElseThrow()
        );

        record.setMechanic(
            userRepository.findById(record.getMechanic().getId()).orElseThrow()
        );

        return repository.save(record);
    }

    public List<ServiceRecords> getAll() {
        return repository.findAll();
    }

    public ServiceRecords getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
    
    public List<ServiceRecords> getCustomerServices(Integer customerId) {
        return repository.findByAppointment_Customer_Id(customerId);
    }
}
