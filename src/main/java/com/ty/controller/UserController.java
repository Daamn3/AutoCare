package com.ty.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ty.entity.user;
import com.ty.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;



@RestController
@RequestMapping("/users")
@Tag(name = "User", description = "User management APIs")
public class UserController {
	@Autowired
	private UserService userService;
	@PostMapping
	@Operation(summary = "Register a new user")
	public user saveUser(@RequestBody user user)
	{
		return userService.saveUser(user);
	}
	@GetMapping
	@Operation(summary = "get all users")
	public List<user> getAllUsers()
	{
		return userService.getAllUsers();
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "get a user by id")
	public user getUserById(@PathVariable int id)
	{
		return userService.getUserById(id);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "delete user by id")
	public String deleteUserById(@PathVariable int id)
	{
	 userService.deleteUser(id);
	 return "User have been deleted successfully";
	}

}
