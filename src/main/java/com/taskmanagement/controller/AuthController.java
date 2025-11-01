package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.AuthResponseDTO;
import com.taskmanagement.dto.LoginDTO;
import com.taskmanagement.dto.RegisterDTO;
import com.taskmanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication APIs")
public class AuthController {
    
    private final UserService userService;
    
    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<ApiResponse<AuthResponseDTO>> register(
            @Valid @RequestBody RegisterDTO registerDTO) {
        AuthResponseDTO response = userService.register(registerDTO);
        ApiResponse<AuthResponseDTO> apiResponse = new ApiResponse<>(
            HttpStatus.CREATED.value(),
            "User registered successfully",
            response
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
    
    @PostMapping("/login")
    @Operation(summary = "Login user")
    public ResponseEntity<ApiResponse<AuthResponseDTO>> login(
            @Valid @RequestBody LoginDTO loginDTO) {
        AuthResponseDTO response = userService.login(loginDTO);
        ApiResponse<AuthResponseDTO> apiResponse = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Login successful",
            response
        );
        return ResponseEntity.ok(apiResponse);
    }
}

