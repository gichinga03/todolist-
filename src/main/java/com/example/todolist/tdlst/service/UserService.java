package com.example.todolist.tdlst.service;

import com.example.todolist.tdlst.model.User;
import com.example.todolist.tdlst.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(User user) {
        User existingUser =
                userRepository.findByUsername(
                        user.getUsername()

                );
        if (existingUser != null) {
            throw new RuntimeException(
                    "username already exists"
            );

        }


        String hashedPassword =
                passwordEncoder.encode(user.getPassword());

        user.setPassword(hashedPassword);

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean login(
            String username,
            String password
    ) {

        User user =
                userRepository.findByUsername(username);

        if (user == null) {
            return false;
        }

        return passwordEncoder.matches(
                password,
                user.getPassword()
        );
    }
}