package com.xp.taches.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.xp.taches.models.Task;
import com.xp.taches.repositories.TaskRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task getTask(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task updateTask(Long id, Task newTask) {
        Task task = getTask(id);
        task.setTitle(newTask.getTitle());
        task.setCompleted(newTask.isCompleted());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
