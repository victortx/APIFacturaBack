package com.ingesis.api_facturas.auth;

public class AuthResponse {
    private String token;
    private String username;

    public AuthResponse(String token, String username) { this.token = token; this.username = username; }

    public String getToken() { return token; }
    public String getUsername() { return username; }
    public void setToken(String token) { this.token = token; }
    public void setUsername(String username) { this.username = username; }
}
