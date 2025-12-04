package com.xp.taches.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.xp.taches.models.Task;
import com.xp.taches.utils.Statut;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldSaveAndFindTask() {
        LocalDate echeance = LocalDate.of(2025, 12, 31);
        Task task = new Task(null, "Test Repo", "Description test", echeance, Statut.A_FAIRE);
        Task saved = taskRepository.save(task);

        assertNotNull(saved.getId());

        Task found = taskRepository.findById(saved.getId()).orElse(null);
        assertEquals("Test Repo", found.getTitle());
        assertEquals("Description test", found.getDescription());
        assertEquals(Statut.A_FAIRE, found.getStatut());
    }

    @Test
    void shouldReturnAllTasks() {
        LocalDate echeance = LocalDate.of(2025, 12, 31);
        taskRepository.save(new Task(null, "A", "Desc A", echeance, Statut.A_FAIRE));
        taskRepository.save(new Task(null, "B", "Desc B", echeance, Statut.EN_COURS));

        List<Task> tasks = taskRepository.findAll();
        assertEquals(2, tasks.size());
    }

    @Test
    void shouldFindTasksByStatut() {
        LocalDate echeance = LocalDate.of(2025, 12, 31);
        taskRepository.save(new Task(null, "Task 1", "Desc 1", echeance, Statut.A_FAIRE));
        taskRepository.save(new Task(null, "Task 2", "Desc 2", echeance, Statut.A_FAIRE));
        taskRepository.save(new Task(null, "Task 3", "Desc 3", echeance, Statut.EN_COURS));

        List<Task> aFaireTasks = taskRepository.findByStatut(Statut.A_FAIRE);
        List<Task> enCoursTasks = taskRepository.findByStatut(Statut.EN_COURS);

        assertEquals(2, aFaireTasks.size());
        assertEquals(1, enCoursTasks.size());
    }
}
