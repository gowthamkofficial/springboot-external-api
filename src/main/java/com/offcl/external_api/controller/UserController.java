package com.offcl.external_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.offcl.external_api.dto.UserDto;
import com.offcl.external_api.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/getAllUsers")
	public List<UserDto> getAllUsers() {
		return this.userService.getAllUsers();
	}
	
	
	@GetMapping("/getUserById/{userId}")
	public UserDto getUserById(@PathVariable Long userId) {
		return this.userService.getUserById(userId);
	}
	
	
	@PostMapping("/createUser")
	public UserDto createUser(@RequestBody UserDto dto) {
		return this.userService.createUser(dto);
	}
	
	
	@DeleteMapping("/deleteUser/{userId}")
	public String deleteUser(@PathVariable Long userId) {
		return this.userService.deleteUser(userId);
	}
	
	

}
