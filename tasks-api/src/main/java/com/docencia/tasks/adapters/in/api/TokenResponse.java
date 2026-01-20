package com.docencia.tasks.adapters.in.api;

public class TokenResponse {

    private String token;

    /**
     * Constructor vacio
     */
    public TokenResponse() {
    }

    /**
     * Constructor con token
     * 
     * @param token - User token.
     */
    public TokenResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

}