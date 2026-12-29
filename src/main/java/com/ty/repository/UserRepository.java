package com.ty.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.entity.Role;
import com.ty.entity.user;

public interface UserRepository extends JpaRepository<user, Integer>{
	user findByEmail(String email);
	
	List<user> findByRole(Role role);

}
