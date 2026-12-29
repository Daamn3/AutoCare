
package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.ServiceTask;
import com.ty.repository.ServiceTaskRepository;
import com.ty.repository.ServiceRecordRepository;

@Service
public class ServiceTaskService {

    @Autowired
    private ServiceTaskRepository repository;

    @Autowired
    private ServiceRecordRepository serviceRecordRepository;

    public ServiceTask save(ServiceTask task) {

        task.setServiceRecords(
            serviceRecordRepository.findById(
                task.getServiceRecords().getId()
            ).orElseThrow()
        );

        return repository.save(task);
    }

    public List<ServiceTask> getAll() {
        return repository.findAll();
    }

    public ServiceTask getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
