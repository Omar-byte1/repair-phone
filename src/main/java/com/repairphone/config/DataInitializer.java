package com.repairphone.config;

import com.repairphone.model.User;
import com.repairphone.model.UserRole;
import com.repairphone.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        if (!userRepository.findByUsername("admin").isPresent()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123"); // In production, hash passwords!
            admin.setRole(UserRole.ADMIN);
            userRepository.save(admin);
        }
        if (!userRepository.findByUsername("repair").isPresent()) {
            User repair = new User();
            repair.setUsername("repair");
            repair.setPassword("repair123");
            repair.setRole(UserRole.REPAIR_PERSON);
            userRepository.save(repair);
        }
    }
} 