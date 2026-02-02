package com.interview.config;

import com.interview.entity.UserEntity;
import com.interview.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        initializeAdminUser();
    }
    
    private void initializeAdminUser() {
        String adminEmail = "admin@interview.com";
        
        // Check if admin user already exists
        if (userRepository.existsByEmail(adminEmail)) {
            log.info("Admin user already exists: {}", adminEmail);
            return;
        }
        
        // Create default admin user
        UserEntity admin = new UserEntity();
        admin.setEmail(adminEmail);
        admin.setPassword(passwordEncoder.encode("Admin@123")); // Default password
        admin.setRole(UserEntity.UserRole.ADMIN);
        admin.setIsActive(true);
        
        userRepository.save(admin);
        
        log.info("=========================================");
        log.info("Admin user created successfully!");
        log.info("Email: {}", adminEmail);
        log.info("Password: Admin@123");
        log.info("Please change the password after first login!");
        log.info("=========================================");
    }
}

