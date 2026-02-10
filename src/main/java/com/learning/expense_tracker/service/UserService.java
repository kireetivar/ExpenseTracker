package com.learning.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.expense_tracker.entity.User;
import com.learning.expense_tracker.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User is not found with id: " + id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        if (user == null) {
            log.warn("User can not be null");
            throw new IllegalArgumentException("User can not be null");
        }
        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User is already exists with email: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User is not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    public User updateUser(Long id, User user) {
        var existingUser = getUser(id);
        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());
        existingUser.setPassword(user.getPassword());
        return userRepository.save(existingUser); 
    }
}
