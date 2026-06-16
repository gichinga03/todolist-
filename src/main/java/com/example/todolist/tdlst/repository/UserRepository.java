package com.example.todolist.tdlst.repository;

import com.example.todolist.tdlst.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {

    User findByUsername(String username);
}

//it generate the sql automatically form the model.user