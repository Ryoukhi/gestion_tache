package com.xp.taches.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.xp.taches.models.Task;
import com.xp.taches.repositories.TaskRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateTask() {
        Task task = new Task(null, "New Task", false);
        Task saved = new Task(1L, "New Task", false);

        when(taskRepository.save(task)).thenReturn(saved);

        Task result = taskService.createTask(task);

        assertEquals(1L, result.getId());
        assertEquals("New Task", result.getTitle());
    }

    @Test
    void shouldReturnTaskById() {
        Task task = new Task(1L, "Task 1", false);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.getTask(1L);

        assertEquals("Task 1", result.getTitle());
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> taskService.getTask(1L));
    }
}
