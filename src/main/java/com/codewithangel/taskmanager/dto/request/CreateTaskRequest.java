package com.codewithangel.taskmanager.dto.request;

import com.codewithangel.taskmanager.entity.Status;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateTaskRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 1, max = 120)
        String title,

        @Size(max = 500)
        String description,

        @NotNull(message = "Status is required")
        Status status,

        @FutureOrPresent(message = "Due date cannot be in the past")
        LocalDate dueDate
) {}
