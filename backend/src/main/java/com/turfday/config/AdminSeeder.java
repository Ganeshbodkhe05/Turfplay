package com.turfday.config;

import com.turfday.entity.User;
import com.turfday.enums.Role;
import com.turfday.enums.UserStatus;
import com.turfday.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin.username:ganeshbodakhe}")
    private String adminUsername;

    @Value("${app.seed.admin.password:Gnb@7447719609}")
    private String adminPassword;

    @Value("${app.seed.admin.email:admin@turfday.in}")
    private String adminEmail;

    @Override
    public void run(String... args) {
        if (userRepository.existsByUsername(adminUsername)) {
            return;
        }

        User admin = User.builder()
                .username(adminUsername)
                .name("Ganesh Bodakhe")
                .email(adminEmail)
                .password(passwordEncoder.encode(adminPassword))
                .role(Role.ADMIN)
                .status(UserStatus.ACTIVE)
                .build();

        userRepository.save(admin);
    }
}
