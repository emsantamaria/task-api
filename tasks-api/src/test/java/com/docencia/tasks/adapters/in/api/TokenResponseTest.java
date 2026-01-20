package com.docencia.tasks.adapters.in.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskResponseTest {

    @Test
    void taskResponseGettersAndSettersTest() {
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Tarea de prueba");
        response.setDescription("Descripción de prueba");
        response.setCompleted(true);

        assertEquals(1L, response.getId());
        assertEquals("Tarea de prueba", response.getTitle());
        assertEquals("Descripción de prueba", response.getDescription());
        assertTrue(response.isCompleted());
    }

    @Test
    void taskResponseAllArgsConstructorTest() {
        TaskResponse response = new TaskResponse(1L, "Título", "Desc", true);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Título", response.getTitle());
        assertEquals("Desc", response.getDescription());
        assertTrue(response.isCompleted());
    }
}