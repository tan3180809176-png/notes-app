package com.example.notes.config;

import com.example.notes.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {

    private final UserRepository userRepository;

    public CurrentUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Long id() {
        // 临时做法：固定返回 demo 用户，第4步改成取登录用户
        return userRepository.findByUsername("demo").orElseThrow().getId();
    }
}