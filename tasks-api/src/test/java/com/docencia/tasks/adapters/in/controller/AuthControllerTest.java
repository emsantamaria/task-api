package com.docencia.tasks.adapters.in.controller;

import com.docencia.tasks.adapters.in.api.LoginRequest;
import com.docencia.tasks.adapters.in.api.TokenResponse;
import com.docencia.tasks.business.AuthService;
import com.docencia.tasks.infrastructure.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthService authService;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthController controller;

    @Test
    void loginSuccessTest() {
        LoginRequest req = new LoginRequest("user", "pass");
        when(authService.validateCredentials("user", "pass")).thenReturn(true);
        when(jwtService.generateToken("user")).thenReturn("mock-token");

        TokenResponse response = controller.login(req);

        assertEquals("mock-token", response.getToken());
    }

    @Test
    void loginFailureTest() {
        LoginRequest req = new LoginRequest("wrong", "pass");
        when(authService.validateCredentials("wrong", "pass")).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> controller.login(req));
    }
}