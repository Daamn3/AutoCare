package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.ServiceCategory;
import com.ty.repository.ServiceCategoryRepository;

@Service
public class ServiceCategoryService {
	    @Autowired
	    private ServiceCategoryRepository repository;

	    public ServiceCategory save(ServiceCategory category) {
	        return repository.save(category);
	    }

	    public List<ServiceCategory> getAll() {
	        return repository.findAll();
	    }

	    public ServiceCategory getById(int id) {
	        return repository.findById(id).orElse(null);
	    }

	    public void delete(int id) {
	        repository.deleteById(id);
	    }
}
