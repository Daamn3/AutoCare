package com.ty.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.entity.user;
import com.ty.repository.UserRepository;

@Service
public class UserService {

	   @Autowired
	    private UserRepository userRepository;

	    public user saveUser(user user) {
	        return userRepository.save(user);
	    }

	    public user getUserById(int id) {
	        return userRepository.findById(id).orElse(null);
	    }

	    public List<user> getAllUsers() {
	        return userRepository.findAll();
	    }

	    public void deleteUser(int id) {
	        userRepository.deleteById(id);
	    }
}
