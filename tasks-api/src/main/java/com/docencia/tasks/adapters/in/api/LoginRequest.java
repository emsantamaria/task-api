package com.docencia.tasks.adapters.in.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LoginRequest {
    @NotNull
    @NotBlank
    private String username;
    
    @NotNull
    @NotBlank
    private String password;

    /**
     * Constructor vacio
     */
    public LoginRequest() {
    }

    /**
     * Constructor con todos los parametros
     * 
     * @param username nombre de usuario
     * @param password contrasenia del usuario
     */
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}