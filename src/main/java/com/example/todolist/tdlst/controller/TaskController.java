package com.example.todolist.tdlst.controller;

import com.example.todolist.tdlst.model.Task;
import com.example.todolist.tdlst.model.User;
import com.example.todolist.tdlst.service.TaskService;
import com.example.todolist.tdlst.service.UserService;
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

    @PutMapping("/{taskId}")
    public Task updateTask(
            @PathVariable Long taskId,
            @RequestBody Task task
    ) {

        return taskService.updateTask(
                taskId,
                task
        );
    }

    @DeleteMapping("/{username}/{taskId}")
    public String deleteTask(
            @PathVariable String username,
            @PathVariable Long taskId

    ) {
        User user =
                userService.findByUsername(username);

        taskService.deleteTask(
                taskId,
                user
        );

        return "Task deleted";
    }
}