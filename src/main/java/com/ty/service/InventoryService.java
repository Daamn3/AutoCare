
package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.Inventory;
import com.ty.repository.InventoryRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository repository;

    public Inventory save(Inventory inventory) {
        return repository.save(inventory);
    }

    public List<Inventory> getAll() {
        return repository.findAll();
    }

    public Inventory getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
