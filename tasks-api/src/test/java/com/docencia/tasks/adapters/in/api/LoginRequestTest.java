package com.docencia.tasks.adapters.in.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    @Test
    void loginRequestGettersAndSettersTest() {
        LoginRequest req = new LoginRequest();
        req.setUsername("user");
        req.setPassword("pass");
        assertEquals("user", req.getUsername());
        assertEquals("pass", req.getPassword());
    }

    @Test
    void loginRequestConstructorTest() {
        LoginRequest req = new LoginRequest("user", "pass");
        assertEquals("user", req.getUsername());
    }
}