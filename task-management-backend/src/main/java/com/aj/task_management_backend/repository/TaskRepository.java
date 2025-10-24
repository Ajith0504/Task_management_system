package com.aj.task_management_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aj.task_management_backend.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>   {
    
    

}
