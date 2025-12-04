package com.xp.taches.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.xp.taches.models.Task;
import com.xp.taches.repositories.TaskRepository;
import com.xp.taches.utils.Statut;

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
        task.setDescription(newTask.getDescription());
        task.setEcheance(newTask.getEcheance());
        task.setStatut(newTask.getStatut());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getTasksByStatut(Statut statut) {
        return taskRepository.findByStatut(statut);
    }

    public Task changeStatut(Long id, Statut newStatut) {
        Task task = getTask(id);
        task.setStatut(newStatut);
        return taskRepository.save(task);
    }
}
