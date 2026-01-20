package com.docencia.tasks.adapters.out.persistence;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskRepositoryTest {

    @Test
    void testGettersAndSetters() {
        TaskJpaEntity taskEntity = new TaskJpaEntity();
        Long id = 1L;
        String title = "Title";
        String description = "Description";
        boolean completed = false;
        taskEntity.setId(id);
        taskEntity.setDescription(description);
        taskEntity.setTitle(title);
        taskEntity.setCompleted(completed);
        Assertions.assertEquals(id, taskEntity.getId());
        Assertions.assertEquals(title, taskEntity.getTitle());
        Assertions.assertEquals(description, taskEntity.getDescription());
        Assertions.assertEquals(completed, taskEntity.isCompleted());
    }
}

