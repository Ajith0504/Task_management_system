package com.aj.task_management_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aj.task_management_backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
