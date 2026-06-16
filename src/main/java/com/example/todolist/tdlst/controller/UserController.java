package com.example.todolist.tdlst.controller;

import com.example.todolist.tdlst.model.LoginRequest;
import com.example.todolist.tdlst.model.User;
import com.example.todolist.tdlst.service.UserService;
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