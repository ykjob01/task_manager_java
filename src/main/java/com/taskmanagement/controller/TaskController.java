package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.TaskDTO;
import com.taskmanagement.entity.Task.TaskStatus;
import com.taskmanagement.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Tasks", description = "Task Management APIs")
public class TaskController {
    
    private final TaskService taskService;
    
    @GetMapping
    @Operation(summary = "Get all user tasks with pagination and filtering")
    public ResponseEntity<ApiResponse<Page<TaskDTO>>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) String search,
            Authentication authentication) {
        
        Sort sort = sortDir.equalsIgnoreCase("ASC") 
            ? Sort.by(sortBy).ascending() 
            : Sort.by(sortBy).descending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<TaskDTO> tasks = taskService.getUserTasks(
            authentication.getName(), 
            status, 
            search, 
            pageable
        );
        
        ApiResponse<Page<TaskDTO>> response = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Tasks retrieved successfully",
            tasks
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID")
    public ResponseEntity<ApiResponse<TaskDTO>> getTaskById(
            @PathVariable Long id,
            Authentication authentication) {
        
        TaskDTO task = taskService.getTaskById(id, authentication.getName());
        ApiResponse<TaskDTO> response = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Task retrieved successfully",
            task
        );
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<ApiResponse<TaskDTO>> createTask(
            @Valid @RequestBody TaskDTO taskDTO,
            Authentication authentication) {
        
        TaskDTO createdTask = taskService.createTask(taskDTO, authentication.getName());
        ApiResponse<TaskDTO> response = new ApiResponse<>(
            HttpStatus.CREATED.value(),
            "Task created successfully",
            createdTask
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update an existing task")
    public ResponseEntity<ApiResponse<TaskDTO>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskDTO taskDTO,
            Authentication authentication) {
        
        TaskDTO updatedTask = taskService.updateTask(id, taskDTO, authentication.getName());
        ApiResponse<TaskDTO> response = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Task updated successfully",
            updatedTask
        );
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    public ResponseEntity<ApiResponse<Void>> deleteTask(
            @PathVariable Long id,
            Authentication authentication) {
        
        taskService.deleteTask(id, authentication.getName());
        ApiResponse<Void> response = new ApiResponse<>(
            HttpStatus.OK.value(),
            "Task deleted successfully",
            null
        );
        return ResponseEntity.ok(response);
    }
}

