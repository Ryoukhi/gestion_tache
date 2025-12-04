package com.xp.taches.models;

import org.junit.jupiter.api.Test;

import com.xp.taches.utils.Statut;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaskTest {

    @Test
    void shouldCreateTask() {
        LocalDate echeance = LocalDate.of(2025, 12, 31);
        Task task = new Task(1L, "Learn Spring Boot TDD", "Description test", echeance, Statut.A_FAIRE);

        assertEquals(1L, task.getId());
        assertEquals("Learn Spring Boot TDD", task.getTitle());
        assertEquals("Description test", task.getDescription());
        assertEquals(echeance, task.getEcheance());
        assertEquals(Statut.A_FAIRE, task.getStatut());
    }

    @Test
    void shouldUpdateTaskStatut() {
        LocalDate echeance = LocalDate.of(2025, 12, 31);
        Task task = new Task(1L, "Learn Spring Boot TDD", "Description test", echeance, Statut.A_FAIRE);

        task.setStatut(Statut.EN_COURS);
        assertEquals(Statut.EN_COURS, task.getStatut());

        task.setStatut(Statut.TERMINEE);
        assertEquals(Statut.TERMINEE, task.getStatut());
    }
}
