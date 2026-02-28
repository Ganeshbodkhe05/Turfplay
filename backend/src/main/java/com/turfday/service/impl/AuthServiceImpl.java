package com.turfday.service.impl;

import com.turfday.dto.AuthDtos;
import com.turfday.entity.PasswordResetToken;
import com.turfday.entity.User;
import com.turfday.enums.Role;
import com.turfday.enums.UserStatus;
import com.turfday.repository.PasswordResetTokenRepository;
import com.turfday.repository.UserRepository;
import com.turfday.security.JwtService;
import com.turfday.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public AuthDtos.JwtResponse register(AuthDtos.RegisterRequest request) {
        Role role = request.role() == null ? Role.USER : request.role();
        User user = User.builder()
                .username(request.username())
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(role)
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(user);
        var principal = new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), java.util.List.of());
        return new AuthDtos.JwtResponse(jwtService.generateToken(principal), user.getUsername(), user.getRole());
    }

    @Override
    public AuthDtos.JwtResponse login(AuthDtos.LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        User user = userRepository.findByUsername(request.username()).orElseThrow();
        var principal = new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), java.util.List.of());
        return new AuthDtos.JwtResponse(jwtService.generateToken(principal), user.getUsername(), user.getRole());
    }

    @Override
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        PasswordResetToken token = PasswordResetToken.builder()
                .userId(user.getId())
                .token(UUID.randomUUID().toString())
                .expiryDate(LocalDateTime.now().plusHours(1))
                .build();
        tokenRepository.save(token);
    }

    @Override
    public void resetPassword(String token, String password) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token).orElseThrow();
        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Token expired");
        }
        User user = userRepository.findById(resetToken.getUserId()).orElseThrow();
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
    }
}
