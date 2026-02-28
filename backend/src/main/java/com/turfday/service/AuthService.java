package com.turfday.service;

import com.turfday.dto.AuthDtos;

public interface AuthService {
    AuthDtos.JwtResponse register(AuthDtos.RegisterRequest request);
    AuthDtos.JwtResponse login(AuthDtos.LoginRequest request);
    void forgotPassword(String email);
    void resetPassword(String token, String password);
}
