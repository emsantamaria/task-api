package com.docencia.tasks.adapters.in.controller;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.mapper.TaskMapper;
import com.docencia.tasks.business.ITaskService;
import com.docencia.tasks.domain.model.Task;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskControllerTest {

    @Mock
    private ITaskService service;

    @Mock
    private TaskMapper mapper;

    @InjectMocks
    private TaskController controller;

    @Test
    void getAllTest() {
        Task task = new Task();
        when(service.getAll()).thenReturn(List.of(task));
        when(mapper.toResponse(task)).thenReturn(new TaskResponse());

        List<TaskResponse> result = controller.getAll();

        assertFalse(result.isEmpty());
        verify(service).getAll();
    }

    @Test
    void getByIdFoundTest() {
        Task task = new Task();
        when(service.getById(1L)).thenReturn(Optional.of(task));
        when(mapper.toResponse(task)).thenReturn(new TaskResponse());

        ResponseEntity<TaskResponse> response = controller.getById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void getByIdNotFoundTest() {
        when(service.getById(1L)).thenReturn(Optional.empty());

        ResponseEntity<TaskResponse> response = controller.getById(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void createTest() {
        TaskRequest request = new TaskRequest();
        Task task = new Task();
        when(mapper.toDomain(request)).thenReturn(task);
        when(service.create(task)).thenReturn(task);
        when(mapper.toResponse(task)).thenReturn(new TaskResponse());

        ResponseEntity<TaskResponse> response = controller.create(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void updateExistingTaskTest() {
        TaskRequest request = new TaskRequest();
        request.setTitle("New Title");
        request.setCompleted(true);
        
        Task updatedTask = new Task();
        when(service.update(eq(1L), any(Task.class))).thenReturn(Optional.of(updatedTask));
        when(mapper.toResponse(updatedTask)).thenReturn(new TaskResponse());

        ResponseEntity<TaskResponse> response = controller.update(1L, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(service).update(eq(1L), any(Task.class));
    }

    @Test
    void updateNonExistingTaskTest() {
        TaskRequest request = new TaskRequest();
        when(service.update(eq(1L), any(Task.class))).thenReturn(Optional.empty());

        ResponseEntity<TaskResponse> response = controller.update(1L, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void deleteSuccessTest() {
        when(service.delete(1L)).thenReturn(true);

        ResponseEntity<Void> response = controller.delete(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void deleteNotFoundTest() {
        when(service.delete(1L)).thenReturn(false);

        ResponseEntity<Void> response = controller.delete(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}