package com.example.steammarket.service;

import com.example.steammarket.model.User;
import com.example.steammarket.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String username, String email, BigDecimal initialBalance) {
        if (username == null || username.isBlank()) {
            throw new RuntimeException("Имя пользователя не может быть пустым");
        }
        if (email == null || !email.contains("@")) {
            throw new RuntimeException("Некорректный email");
        }
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Это имя уже занято");
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setBalance(initialBalance == null ? BigDecimal.ZERO : initialBalance);
        return userRepository.save(user);
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь " + id + " не найден"));
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public void topUp(Long userId, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new RuntimeException("Сумма должна быть больше нуля");
        }
        User user = getById(userId);
        user.setBalance(user.getBalance().add(amount));
        userRepository.update(user);
    }
}