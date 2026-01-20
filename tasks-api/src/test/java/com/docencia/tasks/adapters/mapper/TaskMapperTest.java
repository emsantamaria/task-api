package com.docencia.tasks.adapters.mapper;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskMapperTest {

    private final TaskMapper mapper = new TaskMapperImpl();

    @Test
    void toDomainFromRequestTest() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Tarea 1");
        request.setDescription("Descripción 1");
        request.setCompleted(true);

        Task result = mapper.toDomain(request);

        assertNotNull(result);
        assertEquals("Tarea 1", result.getTitle());
        assertEquals("Descripción 1", result.getDescription());
        assertTrue(result.isCompleted());
    }

    @Test
    void toDomainFromRequestNullTest() {
        assertNull(mapper.toDomain((TaskRequest) null));
    }

    @Test
    void toResponseTest() {
        Task task = new Task(1L, "Tarea 1", "Descripción 1", true);
        TaskResponse result = mapper.toResponse(task);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Tarea 1", result.getTitle());
        assertEquals("Descripción 1", result.getDescription());
        assertTrue(result.isCompleted());
    }

    @Test
    void toResponseNullTest() {
        assertNull(mapper.toResponse(null));
    }

    @Test
    void toJpaTest() {
        Task task = new Task(1L, "Tarea 1", "Descripción 1", true);
        TaskJpaEntity result = mapper.toJpa(task);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Tarea 1", result.getTitle());
        assertEquals("Descripción 1", result.getDescription());
        assertTrue(result.isCompleted());
    }

    @Test
    void toJpaNullTest() {
        assertNull(mapper.toJpa(null));
    }

    @Test
    void toDomainFromEntityTest() {
        TaskJpaEntity entity = new TaskJpaEntity(1L, "Tarea 1", "Descripción 1", true);
        Task result = mapper.toDomain(entity);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Tarea 1", result.getTitle());
        assertEquals("Descripción 1", result.getDescription());
        assertTrue(result.isCompleted());
    }

    @Test
    void toDomainFromEntityNullTest() {
        assertNull(mapper.toDomain((TaskJpaEntity) null));
    }

    @Test
    void updateDomainFromRequestTest() {
        Task task = new Task(1L, "Título Antiguo", "Descripción Antigua", false);
        TaskRequest request = new TaskRequest();
        request.setTitle("Título Nuevo");
        // description es null en el request
        request.setCompleted(true);

        mapper.updateDomainFromRequest(request, task);

        assertEquals("Título Nuevo", task.getTitle());
        assertEquals("Descripción Antigua", task.getDescription()); // Se mantiene por NullValuePropertyMappingStrategy.IGNORE
        assertTrue(task.isCompleted());
    }

    @Test
    void updateDomainFromRequestNullTest() {
        Task task = new Task(1L, "Título", "Descripción", false);
        mapper.updateDomainFromRequest(null, task);
        assertEquals("Título", task.getTitle()); // No debe cambiar nada
    }
}