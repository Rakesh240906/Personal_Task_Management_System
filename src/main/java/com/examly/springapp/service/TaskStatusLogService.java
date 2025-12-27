package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.TaskStatusLog;

public interface TaskStatusLogService {
    TaskStatusLog createStatusLog(TaskStatusLog log);
    List<TaskStatusLog> getAllLogs();
    TaskStatusLog getStatusById(Long id);
    List<TaskStatusLog> getLogsByTask(Long taskId);
    List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}
