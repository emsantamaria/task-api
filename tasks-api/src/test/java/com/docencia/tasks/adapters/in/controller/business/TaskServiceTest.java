package com.docencia.tasks.adapters.in.controller.business;
import com.docencia.tasks.adapters.out.persistence.ITaskPersistenceAdapter;
import com.docencia.tasks.business.TaskService;
import com.docencia.tasks.domain.model.Task;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private ITaskPersistenceAdapter repo;

    @InjectMocks
    private TaskService service;

    @Test
    void createTest() {
        Task task = new Task(null, "Title", "Desc", false);
        when(repo.save(any(Task.class))).thenReturn(new Task(1L, "Title", "Desc", false));

        Task result = service.create(task);

        assertNotNull(result.getId());
        verify(repo).save(task);
    }

    @Test
    void getAllTest() {
        when(repo.findAll()).thenReturn(List.of(new Task()));
        List<Task> result = service.getAll();
        assertEquals(1, result.size());
    }

    @Test
    void getByIdTest() {
        when(repo.findById(1L)).thenReturn(Optional.of(new Task()));
        assertTrue(service.getById(1L).isPresent());
    }

    @Test
    void updateExistingTaskTest() {
        Task existing = new Task(1L, "Old", "Old", false);
        Task patch = new Task(null, "New", "New", true);
        
        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(any(Task.class))).thenAnswer(i -> i.getArgument(0));

        Optional<Task> result = service.update(1L, patch);

        assertTrue(result.isPresent());
        assertEquals("New", result.get().getTitle());
        assertTrue(result.get().isCompleted());
    }

    @Test
    void updateNonExistingTaskTest() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        Optional<Task> result = service.update(1L, new Task());
        assertTrue(result.isEmpty());
    }

    @Test
    void deleteSuccessTest() {
        when(repo.existsById(1L)).thenReturn(true);
        boolean deleted = service.delete(1L);
        assertTrue(deleted);
        verify(repo).deleteById(1L);
    }

    @Test
    void deleteFailTest() {
        when(repo.existsById(1L)).thenReturn(false);
        boolean deleted = service.delete(1L);
        assertFalse(deleted);
        verify(repo, never()).deleteById(anyLong());
    }
}