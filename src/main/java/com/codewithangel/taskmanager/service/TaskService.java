package com.codewithangel.taskmanager.service;
import com.codewithangel.taskmanager.dto.request.CreateTaskRequest;
import com.codewithangel.taskmanager.dto.response.CreateTaskResponse;
import com.codewithangel.taskmanager.entity.Task;
import com.codewithangel.taskmanager.exceptions.GlobalExceptionHandler;
import com.codewithangel.taskmanager.exceptions.TaskNotFound;
import com.codewithangel.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public CreateTaskResponse createTask(CreateTaskRequest request) {

        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setDueDate(request.dueDate());
        task.setCreatedAt(Instant.now());

        Task saved = taskRepository.save(task);

        return new CreateTaskResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.getStatus(),
                saved.getDueDate(),
                saved.getCreatedAt()
        );
    }

    public List<CreateTaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(task -> new CreateTaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getDueDate(),
                        task.getCreatedAt()
                ))
                .toList();
    }

    public CreateTaskResponse getATask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFound(String.format("Task not found with id:%d ",id) ,3 ));

        return new CreateTaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt()
        );
    }
    public CreateTaskResponse updateTask(Long id, CreateTaskRequest request){
        Task taskFromDb = taskRepository.findById(id).orElseThrow(() -> new TaskNotFound(String.format("Task not found with id:%d ",id) ,3 ));
        taskFromDb.setTitle(request.title());
        taskFromDb.setDescription(request.description());
        taskFromDb.setStatus(request.status());
        taskFromDb.setDueDate(request.dueDate());

        Task savedTask = taskRepository.save(taskFromDb);

        return new CreateTaskResponse(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getDescription(),
                savedTask.getStatus(),
                savedTask.getDueDate(),
                savedTask.getCreatedAt()
        );
    }

    public void deleteTask(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFound(String.format("Task not found with id:%d ",id) ,3 ));

        taskRepository.delete(task);
    }

}

