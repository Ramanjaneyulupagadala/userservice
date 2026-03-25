package com.userservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService service;
	
	
	@PostMapping("/save")
	public ResponseEntity<UserResponse> saveUser(@RequestBody UserRequest request) {
		UserResponse saveUser = service.saveUser(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveUser);

	}
	
	@GetMapping("/getuser/{id}")
	public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
		UserResponse user = service.getUser(id);
		return ResponseEntity.ok(user);
		
	}
	
	@PutMapping("/updateuser/{id}")
	public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @RequestBody UserRequest request){
		//UserResponse updateUser = service.updateUser(id, request);	
		return ResponseEntity.ok(service.updateUser(id, request));	
	}
	@DeleteMapping("/deleteuser/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

	    service.deleteUser(id);

	    return ResponseEntity.noContent().build();
	}



}
