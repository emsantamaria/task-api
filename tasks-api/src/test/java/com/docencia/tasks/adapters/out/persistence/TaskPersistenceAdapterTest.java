package com.docencia.tasks.adapters.out.persistence;

import com.docencia.tasks.adapters.mapper.TaskMapper;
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
class TaskPersistenceAdapterTest {

    @Mock
    private TaskRepository jpaRepo;

    @Mock
    private TaskMapper mapper;

    @InjectMocks
    private TaskPersistenceAdapter adapter;

    @Test
    void saveTest() {
        Task task = new Task();
        TaskJpaEntity entity = new TaskJpaEntity();
        
        when(mapper.toJpa(task)).thenReturn(entity);
        when(jpaRepo.save(entity)).thenReturn(entity);
        when(mapper.toDomain(entity)).thenReturn(task);

        Task result = adapter.save(task);
        assertNotNull(result);
    }

    @Test
    void findAllTest() {
        TaskJpaEntity entity = new TaskJpaEntity();
        when(jpaRepo.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(new Task());

        List<Task> result = adapter.findAll();
        assertEquals(1, result.size());
    }

    @Test
    void findByIdTest() {
        TaskJpaEntity entity = new TaskJpaEntity();
        when(jpaRepo.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(new Task());

        assertTrue(adapter.findById(1L).isPresent());
    }

    @Test
    void deleteByIdTest() {
        doNothing().when(jpaRepo).deleteById(1L);
        adapter.deleteById(1L);
        verify(jpaRepo).deleteById(1L);
    }

    @Test
    void existsByIdTest() {
        when(jpaRepo.existsById(1L)).thenReturn(true);
        assertTrue(adapter.existsById(1L));
    }
}