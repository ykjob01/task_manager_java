package com.taskmanagement.service;

import com.taskmanagement.dto.TaskDTO;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.Task.TaskStatus;
import com.taskmanagement.entity.User;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    
    @Mock
    private TaskRepository taskRepository;
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private TaskService taskService;
    
    private User testUser;
    private Task testTask;
    
    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setPassword("encodedPassword");
        testUser.setRole(User.Role.ROLE_USER);
        
        testTask = new Task();
        testTask.setId(1L);
        testTask.setTitle("Test Task");
        testTask.setDescription("Test Description");
        testTask.setStatus(TaskStatus.PENDING);
        testTask.setDeadline(LocalDateTime.now().plusDays(7));
        testTask.setUser(testUser);
        testTask.setCreatedAt(LocalDateTime.now());
        testTask.setUpdatedAt(LocalDateTime.now());
    }
    
    @Test
    void getUserTasks_Success() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Task> taskPage = new PageImpl<>(Arrays.asList(testTask));
        
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByUserId(1L, pageable)).thenReturn(taskPage);
        
        Page<TaskDTO> result = taskService.getUserTasks("testuser", null, null, pageable);
        
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Test Task", result.getContent().get(0).getTitle());
        
        verify(userRepository).findByUsername("testuser");
        verify(taskRepository).findByUserId(1L, pageable);
    }
    
    @Test
    void getUserTasks_UserNotFound() {
        Pageable pageable = PageRequest.of(0, 10);
        
        when(userRepository.findByUsername("nonexistent")).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, 
            () -> taskService.getUserTasks("nonexistent", null, null, pageable));
    }
    
    @Test
    void createTask_Success() {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setTitle("New Task");
        taskDTO.setDescription("New Description");
        taskDTO.setStatus(TaskStatus.PENDING);
        
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.save(any(Task.class))).thenReturn(testTask);
        
        TaskDTO result = taskService.createTask(taskDTO, "testuser");
        
        assertNotNull(result);
        assertEquals("Test Task", result.getTitle());
        
        verify(userRepository).findByUsername("testuser");
        verify(taskRepository).save(any(Task.class));
    }
    
    @Test
    void getTaskById_Success() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testTask));
        
        TaskDTO result = taskService.getTaskById(1L, "testuser");
        
        assertNotNull(result);
        assertEquals("Test Task", result.getTitle());
        assertEquals(1L, result.getId());
    }
    
    @Test
    void getTaskById_NotFound() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, 
            () -> taskService.getTaskById(1L, "testuser"));
    }
    
    @Test
    void updateTask_Success() {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setTitle("Updated Task");
        taskDTO.setDescription("Updated Description");
        taskDTO.setStatus(TaskStatus.IN_PROGRESS);
        
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testTask));
        when(taskRepository.save(any(Task.class))).thenReturn(testTask);
        
        TaskDTO result = taskService.updateTask(1L, taskDTO, "testuser");
        
        assertNotNull(result);
        verify(taskRepository).save(any(Task.class));
    }
    
    @Test
    void deleteTask_Success() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(testTask));
        doNothing().when(taskRepository).delete(testTask);
        
        assertDoesNotThrow(() -> taskService.deleteTask(1L, "testuser"));
        
        verify(taskRepository).delete(testTask);
    }
    
    @Test
    void deleteTask_NotFound() {
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(testUser));
        when(taskRepository.findByIdAndUserId(1L, 1L)).thenReturn(Optional.empty());
        
        assertThrows(ResourceNotFoundException.class, 
            () -> taskService.deleteTask(1L, "testuser"));
    }
}

