package com.codewithangel.taskmanager.controller;

import com.codewithangel.taskmanager.dto.request.CreateTaskRequest;
import com.codewithangel.taskmanager.dto.response.CreateTaskResponse;
import com.codewithangel.taskmanager.entity.Task;
import com.codewithangel.taskmanager.service.TaskService;
import com.codewithangel.taskmanager.shared.ApiErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Task Management", description = "APIs for managing tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(
            summary = "Get all tasks",
            description = "Returns a list of all tasks"
    )
    @ApiResponse(responseCode = "200", description = "Tasks retrieved successfully")
    public List<CreateTaskResponse> getAllTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a task by ID")
    @ApiResponse(responseCode = "200", description = "Task found")
    @ApiResponse(
            responseCode = "404",
            description = "Task not found",
            content = @Content(
                    schema = @Schema(implementation = ApiErrorResponse.class)
            )
    )
    public CreateTaskResponse getATask(@PathVariable Long id){
        return taskService.getATask(id);
    }

    @PostMapping
    @Operation(summary = "Create a new task")
    @ApiResponse(responseCode = "201", description = "Task created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    public ResponseEntity<CreateTaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {

        CreateTaskResponse response = taskService.createTask(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing task")
    @ApiResponse(responseCode = "200", description = "Task updated successfully")
    @ApiResponse(
            responseCode = "404",
            description = "Task not found",
            content = @Content(
                    schema = @Schema(implementation = ApiErrorResponse.class)
            )
    )
    public ResponseEntity<CreateTaskResponse> updateTask(@Valid @PathVariable Long id,
                                           @RequestBody CreateTaskRequest request) {
        CreateTaskResponse response = taskService.updateTask(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a task")
    @ApiResponse(responseCode = "204", description = "Task deleted successfully")
    @ApiResponse(
            responseCode = "404",
            description = "Task not found",
            content = @Content(
                    schema = @Schema(implementation = ApiErrorResponse.class)
            )
    )
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
