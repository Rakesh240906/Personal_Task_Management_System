package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService{
    @Autowired
    private TaskStatusLogRepository repo;

    public TaskStatusLog createStatusLog(TaskStatusLog log){
        return repo.save(log);
    }
    public List<TaskStatusLog> getAllLogs(){
        return repo.findAll();
    }
    public TaskStatusLog getStatusById(Long id){
        return repo.findById(id).orElse(null);
    }
    public List<TaskStatusLog> getLogsByTask(Long taskId){
        return repo.findByTaskId(taskId);
    }

    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus){
        return repo.findByOldStatus(oldStatus);
    }
}
