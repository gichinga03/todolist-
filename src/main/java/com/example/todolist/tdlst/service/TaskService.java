package com.example.todolist.tdlst.service;

import com.example.todolist.tdlst.model.Task;
import com.example.todolist.tdlst.model.User;
import com.example.todolist.tdlst.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getUserTasks(User user) {
        return taskRepository.findByUser(user);
    }

    public Task updateTask(
            Long taskId,
            Task updatedTask
    ) {

        Task task =
                taskRepository.findById(taskId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Task not found"
                                ));

        task.setTaskName(
                updatedTask.getTaskName()
        );

        task.setCompletionDate(
                updatedTask.getCompletionDate()
        );

        task.setStatus(
                updatedTask.getStatus()
        );

        return taskRepository.save(task);
    }
    public void deleteTask(
            Long taskId,
            User user
    ) {

        Task task =
                taskRepository.findById(taskId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Task not found"
                                )
                        );

        if(!task.getUser().getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "You do not own this task"
            );
        }

        taskRepository.delete(task);
    }


    };
