	package com.ty.entity;
	
	import java.time.LocalDateTime;
	
	
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	import jakarta.persistence.ManyToOne;
	
	@Entity
	public class Appointment {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer id;
		private LocalDateTime date;
		private String status;
		private String description;
		@ManyToOne
		@JoinColumn(name = "customer_id")
		private user customer;
		@ManyToOne
		@JoinColumn(name = "vehicle_id")
		private Vehicle vehicle;
		@ManyToOne
		@JoinColumn(name = "service_category_id")
		private ServiceCategory serviceCategory;
		
		@ManyToOne
		@JoinColumn(name = "mechanic_id")
		private user mechanic;
		public user getMechanic() {
			return mechanic;
		}
		public void setMechanic(user mechanic) {
			this.mechanic = mechanic;
		}
		@Override
		public String toString() {
			return "Appointment [id=" + id + ", date=" + date + ", status=" + status + ", description=" + description
					+ ", customer=" + customer + ", vechicle=" + vehicle + ", serviceCategory=" + serviceCategory + "]";
		}
		public Integer getId() {
			return id;
		}
		public void setId(Integer id) {
			this.id = id;
		}
		public LocalDateTime getDate() {
			return date;
		}
		public void setDate(LocalDateTime date) {
			this.date = date;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public user getCustomer() {
			return customer;
		}
		public void setCustomer(user customer) {
			this.customer = customer;
		}
		public Vehicle getVehicle() {
		    return vehicle;
		}
	
		public void setVehicle(Vehicle vehicle) {
		    this.vehicle = vehicle;
		}
		public ServiceCategory getServiceCategory() {
			return serviceCategory;
		}
		public void setServiceCategory(ServiceCategory serviceCategory) {
			this.serviceCategory = serviceCategory;
		}
		
		
	}
