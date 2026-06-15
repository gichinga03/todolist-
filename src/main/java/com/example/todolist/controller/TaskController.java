package com.example.todolist.controller;

import com.example.todolist.model.Task;
import com.example.todolist.model.User;
import com.example.todolist.service.TaskService;
import com.example.todolist.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(
            TaskService taskService,
            UserService userService
    ) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @PostMapping("/{username}")
    public Task addTask(
            @PathVariable String username,
            @RequestBody Task task
    ) {

        User user =
                userService.findByUsername(username);

        task.setUser(user);

        return taskService.saveTask(task);
    }

    @GetMapping("/{username}")
    public List<Task> getTasks(
            @PathVariable String username
    ) {

        User user =
                userService.findByUsername(username);

        return taskService.getUserTasks(user);
    }
}