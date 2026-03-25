package com.userservice.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.userservice.dto.UserMapper;
import com.userservice.dto.UserRequest;
import com.userservice.dto.UserResponse;
import com.userservice.entity.User;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository repository;
	private final UserMapper mapper;

	@Override
	public UserResponse saveUser(UserRequest request) {
		User user = mapper.toEntity(request);
		// User save = repository.save(user);
		return mapper.toResponse(repository.save(user));
	}

	@Override
	public UserResponse getUser(Long id) {

		return repository.findById(id).map(mapper::toResponse)
				.orElseThrow(() -> new UserNotFoundException("user not found with id " + id));
	}

	@Override
	public UserResponse updateUser(Long id, UserRequest data) {

		User user = repository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("user not found with id " + id));

		  mapper.updateEntity(data, user);
		  
		  User updateUser = repository.save(user);

		return mapper.toResponse(updateUser);

	}

	@Override
	public void deleteUser(Long id) {

		if (!repository.existsById(id)) {
			
			throw new UserNotFoundException("user not found with id " + id);
		}
		repository.deleteById(id);	
	}

}
