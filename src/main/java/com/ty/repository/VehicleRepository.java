package com.ty.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer>{
	List<Vehicle> findByOwnerId(Integer ownerId);
	Vehicle findByIdAndOwnerId(Integer id, Integer ownerId);
}
