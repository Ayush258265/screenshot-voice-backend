package com.voiceannotated.screenshot.controller;

import com.voiceannotated.screenshot.dto.ApiResponseDTO;
import com.voiceannotated.screenshot.dto.LoginDTO;
import com.voiceannotated.screenshot.dto.RegisterDTO;
import com.voiceannotated.screenshot.dto.UserDTO;
import com.voiceannotated.screenshot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	@Autowired
	private UserService userService;

	@PostMapping("/register")
	public ResponseEntity<ApiResponseDTO<UserDTO>> register(@RequestBody RegisterDTO registerDTO) {
		UserDTO newUser = userService.register(registerDTO);
		return ResponseEntity.ok(ApiResponseDTO.success("Registration successful", newUser));
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponseDTO<UserDTO>> login(@RequestBody LoginDTO loginDTO) {
		UserDTO user = userService.login(loginDTO);
		return ResponseEntity.ok(ApiResponseDTO.success("Login successful", user));
	}

	@GetMapping("/user/{userId}")
	public ResponseEntity<ApiResponseDTO<UserDTO>> getUser(@PathVariable Long userId) {
		UserDTO user = userService.getUserDTOById(userId);
		return ResponseEntity.ok(ApiResponseDTO.success(user));
	}
}