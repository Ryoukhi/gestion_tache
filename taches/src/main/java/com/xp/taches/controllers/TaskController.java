package com.xp.taches.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.xp.taches.models.Task;
import com.xp.taches.services.TaskService;
import com.xp.taches.utils.Statut;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<Task> getAll() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskService.getTask(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @GetMapping("/filter/{statut}")
    public List<Task> getTasksByStatut(@PathVariable Statut statut) {
        return taskService.getTasksByStatut(statut);
    }

    @PatchMapping("/{id}/statut/{statut}")
    public Task changeStatut(@PathVariable Long id, @PathVariable Statut statut) {
        return taskService.changeStatut(id, statut);
    }
}
