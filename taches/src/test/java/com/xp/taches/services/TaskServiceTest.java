package com.xp.taches.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.xp.taches.models.Task;
import com.xp.taches.repositories.TaskRepository;
import com.xp.taches.utils.Statut;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private LocalDate echeance;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        echeance = LocalDate.of(2025, 12, 31);
    }

    @Test
    void shouldCreateTask() {
        Task task = new Task(null, "New Task", "Description", echeance, Statut.A_FAIRE);
        Task saved = new Task(1L, "New Task", "Description", echeance, Statut.A_FAIRE);

        when(taskRepository.save(task)).thenReturn(saved);

        Task result = taskService.createTask(task);

        assertEquals(1L, result.getId());
        assertEquals("New Task", result.getTitle());
    }

    @Test
    void shouldReturnTaskById() {
        Task task = new Task(1L, "Task 1", "Description 1", echeance, Statut.A_FAIRE);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.getTask(1L);

        assertEquals("Task 1", result.getTitle());
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> taskService.getTask(1L));
    }

    @Test
    void shouldGetTasksByStatut() {
        Task task1 = new Task(1L, "Task 1", "Desc 1", echeance, Statut.A_FAIRE);
        Task task2 = new Task(2L, "Task 2", "Desc 2", echeance, Statut.A_FAIRE);
        List<Task> tasks = Arrays.asList(task1, task2);

        when(taskRepository.findByStatut(Statut.A_FAIRE)).thenReturn(tasks);

        List<Task> result = taskService.getTasksByStatut(Statut.A_FAIRE);

        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findByStatut(Statut.A_FAIRE);
    }

    @Test
    void shouldChangeStatut() {
        Task task = new Task(1L, "Task 1", "Description 1", echeance, Statut.A_FAIRE);
        Task updatedTask = new Task(1L, "Task 1", "Description 1", echeance, Statut.EN_COURS);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(updatedTask);

        Task result = taskService.changeStatut(1L, Statut.EN_COURS);

        assertEquals(Statut.EN_COURS, result.getStatut());
        verify(taskRepository, times(1)).save(any(Task.class));
    }
}
