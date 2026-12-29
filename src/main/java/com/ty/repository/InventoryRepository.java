package com.ty.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer>{

}
