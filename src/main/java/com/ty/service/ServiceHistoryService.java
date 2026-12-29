
package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.ServiceHistory;
import com.ty.repository.ServiceHistoryRepository;
import com.ty.repository.ServiceRecordRepository;

@Service
public class ServiceHistoryService {

    @Autowired
    private ServiceHistoryRepository repository;

    @Autowired
    private ServiceRecordRepository serviceRecordRepository;

    public ServiceHistory save(ServiceHistory history) {

        history.setServiceRecords(
            serviceRecordRepository.findById(
                history.getServiceRecords().getId()
            ).orElseThrow()
        );

        return repository.save(history);
    }

    public List<ServiceHistory> getAll() {
        return repository.findAll();
    }

    public ServiceHistory getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
