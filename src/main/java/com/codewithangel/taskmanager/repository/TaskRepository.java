package com.codewithangel.taskmanager.repository;

import com.codewithangel.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TaskRepository extends JpaRepository<Task, Long> {
}
