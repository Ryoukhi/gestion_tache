package com.xp.taches.controllers;


import com.xp.taches.models.Task;
import com.xp.taches.services.TaskService;
import com.xp.taches.utils.Statut;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import tools.jackson.databind.ObjectMapper;

@org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final LocalDate echeance = LocalDate.of(2025, 12, 31);

    @Test
    void shouldReturnListOfTasks() throws Exception {
        when(taskService.getAllTasks()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void shouldCreateTask() throws Exception {
        Task task = new Task(null, "Test", "Description", echeance, Statut.A_FAIRE);
        Task saved = new Task(1L, "Test", "Description", echeance, Statut.A_FAIRE);

        when(taskService.createTask(task)).thenReturn(saved);

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void shouldReturnTasksByStatut() throws Exception {
        Task task1 = new Task(1L, "Task 1", "Desc 1", echeance, Statut.A_FAIRE);
        Task task2 = new Task(2L, "Task 2", "Desc 2", echeance, Statut.A_FAIRE);

        when(taskService.getTasksByStatut(Statut.A_FAIRE)).thenReturn(Arrays.asList(task1, task2));

        mockMvc.perform(get("/tasks/filter/A_FAIRE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }

    @Test
    void shouldChangeTaskStatut() throws Exception {
        Task updated = new Task(1L, "Task 1", "Description", echeance, Statut.EN_COURS);

        when(taskService.changeStatut(1L, Statut.EN_COURS)).thenReturn(updated);

        mockMvc.perform(patch("/tasks/1/statut/EN_COURS"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut").value("EN_COURS"));
    }
}
