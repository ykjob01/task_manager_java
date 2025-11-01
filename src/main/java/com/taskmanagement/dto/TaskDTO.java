package com.taskmanagement.dto;

import com.taskmanagement.entity.Task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDTO {
    
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;
    
    private String description;
    
    private TaskStatus status;
    
    private LocalDateTime deadline;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}

