package com.ty.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.ServiceRecords;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecords, Integer>{
	
	List<ServiceRecords> findByAppointment_Customer_Id(Integer customerId);
	
	 boolean existsByAppointment_Id(Integer appointmentId);

}
