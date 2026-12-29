package com.ty.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.MaintenanceSchedule;

public interface MaintenanceScheduleRepository extends JpaRepository<MaintenanceSchedule, Integer>{

}
