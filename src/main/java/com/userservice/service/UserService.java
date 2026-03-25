package com.userservice.service;

import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.entity.User;

public interface UserService {
	
	public UserResponse saveUser(UserRequest request);
	public UserResponse getUser(Long id);
	public UserResponse updateUser(Long id, UserRequest user);
	public void deleteUser(Long id);

}
