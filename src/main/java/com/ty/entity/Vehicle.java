package com.ty.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Vehicle {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String regNo;
	private String brand;
	private String model;
	private String fuelType;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private user owner;

	@Override
	public String toString() {
		return "Vehicle [RegNo=" + regNo + ", Brand=" + brand + ", Model=" + model + ", FuelType=" + fuelType
				+ ", owner=" + owner + "]";
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
	    this.regNo = regNo;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
	    this.brand = brand;
	}
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
	    this.model = model;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
	    this.fuelType = fuelType;
	}

	public user getOwner() {
		return owner;
	}

	public void setOwner(user owner) {
		this.owner = owner;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	

    
    
}
