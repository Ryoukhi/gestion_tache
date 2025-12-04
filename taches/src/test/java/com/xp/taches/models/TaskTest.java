package com.xp.taches.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class TaskTest {

    @Test
    void shouldCreateTask() {
        Task task = new Task(1L, "Learn Spring Boot TDD", false);

        assertEquals(1L, task.getId());
        assertEquals("Learn Spring Boot TDD", task.getTitle());
        assertFalse(task.isCompleted());
    }
}
