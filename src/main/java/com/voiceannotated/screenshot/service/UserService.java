package com.voiceannotated.screenshot.service;

import com.voiceannotated.screenshot.dto.LoginDTO;
import com.voiceannotated.screenshot.dto.RegisterDTO;
import com.voiceannotated.screenshot.dto.UserDTO;
import com.voiceannotated.screenshot.exception.DuplicateResourceException;
import com.voiceannotated.screenshot.exception.ResourceNotFoundException;
import com.voiceannotated.screenshot.exception.UnauthorizedException;
import com.voiceannotated.screenshot.entity.User;
import com.voiceannotated.screenshot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	// Register new user
	public UserDTO register(RegisterDTO registerDTO) {
		// Check if username already exists
		if (userRepository.existsByUsername(registerDTO.getUsername())) {
			throw new DuplicateResourceException("Username already exists: " + registerDTO.getUsername());
		}

		// Check if email already exists
		if (userRepository.existsByEmail(registerDTO.getEmail())) {
			throw new DuplicateResourceException("Email already exists: " + registerDTO.getEmail());
		}

		// Create new user (plain text password - will encrypt later in Step 4)
		User user = new User(registerDTO.getUsername(), registerDTO.getEmail(), registerDTO.getPassword());

		User savedUser = userRepository.save(user);

		return new UserDTO(savedUser.getId(), savedUser.getUsername(), savedUser.getEmail());
	}

	// Login user
	public UserDTO login(LoginDTO loginDTO) {
		User user = userRepository.findByUsername(loginDTO.getUsername())
				.orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

		// Check password (plain text - will encrypt later)
		if (!user.getPassword().equals(loginDTO.getPassword())) {
			throw new UnauthorizedException("Invalid username or password");
		}

		return new UserDTO(user.getId(), user.getUsername(), user.getEmail());
	}

	// Get user by ID
	public User getUserById(Long userId) {
		return userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", userId));
	}

	// Validate user exists
	public boolean userExists(Long userId) {
		return userRepository.existsById(userId);
	}

	// Add this method to UserService.java
	public UserDTO getUserDTOById(Long userId) {
		User user = getUserById(userId);
		return new UserDTO(user.getId(), user.getUsername(), user.getEmail());
	}
}