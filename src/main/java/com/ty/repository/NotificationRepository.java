package com.ty.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer>{

}
