package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Task;
import com.examly.springapp.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired
    private TaskRepository repo;

    public Task saveTask(Task task){
        return repo.save(task);
    }
    public List<Task> getAllTasks(){
        return repo.findAll();
    }
    public Task getTaskById(Long id){
        return repo.findById(id).orElse(null);
    }
    public Task updateTask(Long id,Task task){
        Task exsistingTask = repo.findById(id).orElse(null);
        if(exsistingTask == null) {
            return null;
        }
        exsistingTask.setTitle(task.getTitle());
        exsistingTask.setDescription(task.getDescription());
        exsistingTask.setPriority(task.getPriority());
        exsistingTask.setStatus(task.getStatus());
        exsistingTask.setDate(task.getDate());
        exsistingTask.setCreatedBy(task.getCreatedBy());
        return repo.save(exsistingTask);
    }
    public void deleteTask(Long id){
        repo.deleteById(id);
    }
    public List<Task> getTaskByUser(Long userId){
        return repo.findByCreatedById(userId);
    }

    public List<Task> getTaskByStatus(String status){
        return repo.findByStatus(status);
    }
}
