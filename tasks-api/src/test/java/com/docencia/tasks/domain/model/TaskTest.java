package com.docencia.tasks.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void taskGettersAndSettersTest() {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Título");
        task.setDescription("Descripción");
        task.setCompleted(true);

        assertEquals(1L, task.getId());
        assertEquals("Título", task.getTitle());
        assertEquals("Descripción", task.getDescription());
        assertTrue(task.isCompleted());
    }

    @Test
    void taskAllArgsConstructorTest() {
        Task task = new Task(1L, "Título", "Descripción", true);
        assertNotNull(task);
        assertEquals(1L, task.getId());
    }
}