package com.ty.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ServiceTask {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private String taskName;
	    private String description;
	    private String status;
	    private double laborCost;

	    @ManyToOne
	    @JoinColumn(name = "service_record_id")
	    private ServiceRecords serviceRecords;

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getTaskName() {
			return taskName;
		}

		public void setTaskName(String taskName) {
			this.taskName = taskName;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public double getLaborCost() {
			return laborCost;
		}

		public void setLaborCost(double laborCost) {
			this.laborCost = laborCost;
		}

		public ServiceRecords getServiceRecords() {
			return serviceRecords;
		}

		public void setServiceRecords(ServiceRecords serviceRecords) {
			this.serviceRecords = serviceRecords;
		}
	    
	    
	}

