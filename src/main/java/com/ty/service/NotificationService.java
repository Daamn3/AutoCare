
package com.ty.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.Notification;
import com.ty.repository.NotificationRepository;
import com.ty.repository.UserRepository;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repository;

    @Autowired
    private UserRepository userRepository;

    public Notification save(Notification notification) {

        notification.setUser(
            userRepository.findById(
                notification.getUser().getId()
            ).orElseThrow()
        );

        return repository.save(notification);
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public Notification getById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
