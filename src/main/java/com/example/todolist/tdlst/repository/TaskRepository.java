package com.example.todolist.tdlst.repository;
import com.example.todolist.tdlst.model.Task;
import com.example.todolist.tdlst.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);
}