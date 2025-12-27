package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TaskStatusLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // private String content;
    // private LocalDateTime updatedAt;
    private String oldStatus;
    private String newStatus;
    private LocalDateTime changeDate; 
    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User changedByUser;

    public TaskStatusLog() {}
    public TaskStatusLog (String oldStatus,String newStatus,LocalDateTime changeDate,Task task, User changedByUser){
        // this.content = content;
        // this.updatedAt = updatedAt;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changeDate = changeDate;
        this.task = task;
        this.changedByUser = changedByUser;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    // public String getContent() {return content;}
    // public void setContent(String content) {this.content = content;}

    public String getOldStatus() {return oldStatus;}
    public void setOldStatus(String oldStatus) {this.oldStatus = oldStatus;}

    public String getNewStatus() {return newStatus;}
    public void setNewStatus(String newStatus) {this.newStatus = newStatus;}

    public LocalDateTime getChangeDate() {return changeDate;}
    public void setChangeDate(LocalDateTime changeDate) {this.changeDate = changeDate;}
    
    public Task getTask() {return task;}
    public void setTask(Task task) {this.task = task;}

    public User getChangedByUSer() {return changedByUser;}
    public void setChangedByUSer(User changedByUser) {this.changedByUser = changedByUser;}
}
