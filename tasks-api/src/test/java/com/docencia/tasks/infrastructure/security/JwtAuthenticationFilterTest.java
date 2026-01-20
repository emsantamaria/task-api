package com.docencia.tasks.infrastructure.security;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthenticationFilterTest {

    private static JwtAuthenticationFilter authFilter;
    private static JwtService jwtServiceMock;
    private static HttpServletRequest requestMock;
    private static HttpServletResponse responseMock;
    private static FilterChain filterChainMock;
    private static UserDetailsService userDetailsServiceMock;

    @BeforeEach
    void beforeEach() {
        SecurityContextHolder.getContext().setAuthentication(null);
        jwtServiceMock = mock(JwtService.class);
        userDetailsServiceMock = mock(UserDetailsService.class);
        authFilter = new JwtAuthenticationFilter(jwtServiceMock, userDetailsServiceMock);

        requestMock = mock(HttpServletRequest.class);
        responseMock = mock(HttpServletResponse.class);
        filterChainMock = mock(FilterChain.class);
    }

    @Test
    void testNoBearerTokenGoesBad() throws ServletException, IOException {
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNull(SecurityContextHolder.getContext().getAuthentication());
        when(requestMock.getHeader("Authorization")).thenReturn("tokensito 1234");
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void testEmptyTokenGoesBad() throws ServletException, IOException {
        when(requestMock.getHeader("Authorization")).thenReturn("Bearer ");
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void testNullOrEmptyUsernameInTokenGoesBad() throws ServletException, IOException {
        when(requestMock.getHeader("Authorization")).thenReturn("Bearer Token1231231");

        when(jwtServiceMock.extractUsername(anyString())).thenReturn(null);
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNull(SecurityContextHolder.getContext().getAuthentication());

        when(jwtServiceMock.extractUsername(anyString())).thenReturn("");
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void testGoodTokenEndsWithAuthentication() throws ServletException, IOException {
        when(requestMock.getHeader("Authorization")).thenReturn("Bearer Token123");
        when(jwtServiceMock.extractUsername(anyString())).thenReturn("token45667");
        when(jwtServiceMock.isValid(anyString())).thenReturn(true);
        UserDetails userDetailsMock = mock(UserDetails.class);
        when(userDetailsServiceMock.loadUserByUsername("token45667")).thenReturn(userDetailsMock);
        authFilter.doFilterInternal(requestMock, responseMock, filterChainMock);
        Assertions.assertNotNull(SecurityContextHolder.getContext().getAuthentication());
    }
}