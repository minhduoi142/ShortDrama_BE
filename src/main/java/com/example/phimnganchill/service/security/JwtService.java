package com.example.phimnganchill.service.security;

public interface JwtService {
    public String generateToken(String email);
    public String extractEmail(String token);
    public boolean validateToken(String token, String email);
    public boolean isTokenExpired(String token);
}
