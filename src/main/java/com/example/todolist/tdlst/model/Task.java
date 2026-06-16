package com.example.todolist.tdlst.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/*
 REFERENCE GUIDE FOR THIS CLASS:

 @Entity: Tells the framework that this Task class represents a table in your database.

 @Table(name = "tasks"): Specifies that the exact name of the database table should be tasks.

 @Id: Marks the id variable as the primary key for the table.

 @GeneratedValue: Tells the database to automatically handle the ID numbers for you
                  (like 1, 2, 3...) whenever a new task is saved.

 @ManyToOne & @JoinColumn: Defines a relationship between tables—in this case,
                           stating that many tasks can belong to one single User.

 @PrePersist: Tells the system to run the prePersist() method automatically right
              before saving a new task to the database (which is how your
              dateCreated gets automatically set to today's date).
*/

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String taskName;
    private LocalDate dateCreated;
    private LocalDate completionDate;
    private String status;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Task() {
    }

    @PrePersist
    public void prePersist(){
        dateCreated = LocalDate.now();

        if(status==null)
        {
            status ="PENDING";
        }
    };

    public Long getId() {
        return id;
    }

    public String getTaskName() {
        return this.taskName = taskName;
    }
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
    public LocalDate getDateCreated(){
        return dateCreated;
    }
    public LocalDate getCompletionDate(){
        return completionDate;
    }
    public void setCompletionDate(LocalDate completionDate){
        this.completionDate = completionDate;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status
    ) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(
            User user
    ) {
        this.user = user;
    }
}

