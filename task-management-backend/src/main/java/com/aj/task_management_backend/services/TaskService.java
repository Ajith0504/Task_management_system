package com.aj.task_management_backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aj.task_management_backend.entity.Task;
import com.aj.task_management_backend.repository.TaskRepository;

@Service
public class TaskService {


    @Autowired
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }
    
    public List<Task> getAllTasks(){

        return taskRepository.findAll();
    }

    public Task createTask(Task task){

        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updatedTask){
        return taskRepository.findById(id)
        .map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setStatus(updatedTask.getStatus());
            return taskRepository.save(task);
        })
        .orElseThrow(() -> new RuntimeException("Task Not Found"));
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }
}