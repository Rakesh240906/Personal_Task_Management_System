package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
    @Autowired
    private TaskStatusLogService service;

    @PostMapping
    public ResponseEntity<TaskStatusLog> createStatusLog(@RequestBody TaskStatusLog log){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStatusLog(log));
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllLogs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getStatusById(@PathVariable Long id){
        TaskStatusLog tasks = service.getStatusById(id);
        if(tasks == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(tasks);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTask(
        @PathVariable Long taskId
    ){
        List<TaskStatusLog> logs = service.getLogsByTask(taskId);
        return logs.isEmpty() ? 
            ResponseEntity.status(HttpStatus.NO_CONTENT).body(null) : 
            ResponseEntity.status(HttpStatus.OK).body(logs);
    } 

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<String> getByOldStatus(@PathVariable String oldStatus){
        List<TaskStatusLog> logs = service.getLogsByOldStatus(oldStatus);
        if(logs.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No logs found with oldStatus: "+oldStatus);
        }
        return ResponseEntity.ok(logs.toString());
    }
}
