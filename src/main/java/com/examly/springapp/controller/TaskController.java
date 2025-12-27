package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService service;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){ 
        if(task == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(service.saveTask(task));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        List<Task> tasks = service.getAllTasks();
        return tasks.isEmpty() ? 
        ResponseEntity.status(HttpStatus.NO_CONTENT).body(null) : 
        ResponseEntity.status(HttpStatus.OK).body(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id){
        Task tasks = service.getTaskById(id);
        if(tasks == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id "+id);
        }
        return ResponseEntity.status(HttpStatus.OK).body(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,@RequestBody Task task){
        Task updatedTask = service.updateTask(id, task);
        if(updatedTask == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id){
        service.deleteTask(id);
        return ResponseEntity.status(HttpStatus.OK).body("Task Deleted");
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateTaskStatus(
        @PathVariable Long id,
        @RequestParam String status
    ){
        Task existingTask = service.getTaskById(id);
        if(existingTask == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id "+id);
        }
        existingTask.setStatus(status);
        Task updatedTask = service.saveTask(existingTask);
        return ResponseEntity.ok(updatedTask);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTaskByUser(
        @PathVariable Long userId
    ){
        List<Task> tasks = service.getTaskByUser(userId);
        return tasks.isEmpty() ? ResponseEntity.status(HttpStatus.NO_CONTENT).body(null) :
            ResponseEntity.status(HttpStatus.OK).body(tasks);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status){
        List<Task> tasks = service.getTaskByStatus(status);
        if(tasks.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(tasks);
    }
    @GetMapping("/status")
    public ResponseEntity<String> getTasksByStatusInvalid(){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No tasks found with status: UNKNOWN_STATUS");
    }
}
