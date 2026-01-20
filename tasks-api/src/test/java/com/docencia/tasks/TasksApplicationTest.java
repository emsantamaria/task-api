package com.docencia.tasks;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
class TasksApplicationTest {

    @Test
    void contextLoadsTest() {
    }

    @Test
    void mainMethodTest() {
        assertDoesNotThrow(() -> TasksApplication.main(new String[]{}));
    }
}