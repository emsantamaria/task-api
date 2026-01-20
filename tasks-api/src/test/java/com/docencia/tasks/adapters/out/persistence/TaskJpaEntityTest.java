package com.docencia.tasks.adapters.out.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskJpaEntityTest {

    @Test
    void entityGettersAndSettersTest() {
        TaskJpaEntity entity = new TaskJpaEntity();
        entity.setId(1L);
        entity.setTitle("T");
        entity.setDescription("D");
        entity.setCompleted(true);

        assertEquals(1L, entity.getId());
        assertEquals("T", entity.getTitle());
        assertEquals("D", entity.getDescription());
        assertTrue(entity.isCompleted());
    }

    @Test
    void entityConstructorTest() {
        TaskJpaEntity entity = new TaskJpaEntity(1L, "T", "D", true);
        assertEquals(1L, entity.getId());
    }
}