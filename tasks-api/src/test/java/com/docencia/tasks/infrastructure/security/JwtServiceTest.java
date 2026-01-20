package com.docencia.tasks.infrastructure.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;
    private final String secret = "myverysecretkeythatisatleast32characterslong";

    @BeforeEach
    void setUp() {
        jwtService = new JwtService(secret, 60);
    }

    @Test
    void generateAndExtractUsernameTest() {
        String token = jwtService.generateToken("testUser");
        String username = jwtService.extractUsername(token);
        assertEquals("testUser", username);
    }

    @Test
    void isValidSuccessTest() {
        String token = jwtService.generateToken("testUser");
        assertTrue(jwtService.isValid(token));
    }

    @Test
    void isValidFailTest() {
        assertFalse(jwtService.isValid("invalid-token"));
    }
}