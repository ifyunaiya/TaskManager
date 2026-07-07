package com.codewithangel.taskmanager.dto.response;

import com.codewithangel.taskmanager.dto.request.CreateTaskRequest;
import com.codewithangel.taskmanager.entity.Status;

import java.time.Instant;
import java.time.LocalDate;

public record CreateTaskResponse(
        Long id,
        String title,
        String description,
        Status status,
        LocalDate dueDate,
        Instant createdAt
) {}
