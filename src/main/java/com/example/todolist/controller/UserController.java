package com.example.todolist.controller;

import com.example.todolist.model.LoginRequest;
import com.example.todolist.model.User;
import com.example.todolist.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request
    ) {

        boolean success =
                userService.login(
                        request.getUsername(),
                        request.getPassword()
                );

        if(success) {
            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}