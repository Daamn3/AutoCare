package com.ty.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class ServiceRecords {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private LocalDateTime start_time;
	private LocalDateTime cmplt_time;
	private String note;
	private String status;
	@OneToOne
	@JoinColumn(name = "appointment_id")
	private Appointment appointment;
	@ManyToOne
	@JoinColumn(name = "mechanic_id")
	private user mechanic;
	@Override
	public String toString() {
		return "ServiceRecords [id=" + id + ", start_time=" + start_time + ", cmplt_time=" + cmplt_time + ", note="
				+ note + ", status=" + status + ", appointment=" + appointment + ", mechanic=" + mechanic + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public LocalDateTime getStart_time() {
		return start_time;
	}
	public void setStart_time(LocalDateTime start_time) {
		this.start_time = start_time;
	}
	public LocalDateTime getCmplt_time() {
		return cmplt_time;
	}
	public void setCmplt_time(LocalDateTime cmplt_time) {
		this.cmplt_time = cmplt_time;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Appointment getAppointment() {
		return appointment;
	}
	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	public user getMechanic() {
		return mechanic;
	}
	public void setMechanic(user mechanic) {
		this.mechanic = mechanic;
	}
	
	
}
