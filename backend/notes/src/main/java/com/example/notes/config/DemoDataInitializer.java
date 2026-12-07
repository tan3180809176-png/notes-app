package com.example.notes.config;

import com.example.notes.entity.User;
import com.example.notes.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    public DemoDataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("demo")) {
            User user = new User();
            user.setUsername("demo");
            user.setPassword("demo"); // 临时用，第4步会删除这个类
            userRepository.save(user);
        }
    }
}