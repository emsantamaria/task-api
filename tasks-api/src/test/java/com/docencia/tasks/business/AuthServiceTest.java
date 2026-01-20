package com.docencia.tasks.business;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private final AuthService authService = new AuthService();

    @Test
    void validateCredentialsSuccessTest() {
        assertTrue(authService.validateCredentials("user", "pass"));
    }

    @Test
    void validateCredentialsFailTest() {
        assertFalse(authService.validateCredentials("wrong", "pass"));
        assertFalse(authService.validateCredentials("user", "wrong"));
    }
}