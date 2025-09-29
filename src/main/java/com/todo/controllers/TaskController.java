package com.todo.controllers;

import com.todo.dtos.requests.TaskRequest;
import com.todo.dtos.responses.TaskResponse;
import com.todo.models.Task;
import com.todo.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/createTask")
    public TaskResponse createTask(@RequestBody TaskRequest request) {
        return taskService.createTask(request);
    }

    @GetMapping("/getAllTasks")
    public List<TaskResponse> getAllTasks() {
        return taskService.getAllTasks();
    }



    @PutMapping("/update/{id}")
    public TaskResponse updateTask(@PathVariable("id") String id, @RequestBody TaskRequest request) {
        return taskService.updateTask(id, request);
    }


    @DeleteMapping("/{id}")
    public Map<String, String> deleteTask(@PathVariable ("id") String id) {
        taskService.deleteTask(id);
        return Map.of("message", "Task deleted successfully");
    }

}
