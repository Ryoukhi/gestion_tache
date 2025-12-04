package com.xp.taches.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.xp.taches.models.Task;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldSaveAndFindTask() {
        Task task = new Task(null, "Test Repo", false);
        Task saved = taskRepository.save(task);

        assertNotNull(saved.getId());

        Task found = taskRepository.findById(saved.getId()).orElse(null);
        assertEquals("Test Repo", found.getTitle());
    }

    @Test
    void shouldReturnAllTasks() {
        taskRepository.save(new Task(null, "A", false));
        taskRepository.save(new Task(null, "B", false));

        List<Task> tasks = taskRepository.findAll();
        assertEquals(2, tasks.size());
    }
}
