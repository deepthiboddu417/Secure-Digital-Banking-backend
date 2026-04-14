package com.example.demo.dto;

public class AuthResponse {
    private String token;
    private String accountNumber;

    // Standard Constructor - This fixes the red line in AuthService
    public AuthResponse(String token, String accountNumber) {
        this.token = token;
        this.accountNumber = accountNumber;
    }

    // Getters and Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
}