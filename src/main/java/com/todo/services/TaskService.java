package com.todo.services;


import com.todo.dtos.requests.TaskRequest;
import com.todo.dtos.responses.TaskResponse;
import com.todo.models.Task;
import com.todo.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import static com.todo.utils.mappers.TaskMapper.mapResponse;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());

        Task savedTask = taskRepository.save(task);

        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setId(savedTask.getId());
        taskResponse.setTitle(savedTask.getTitle());
        taskResponse.setDescription(savedTask.getDescription());
        taskResponse.setCompleted(savedTask.isCompleted());
        return taskResponse;
    }

    public List<TaskResponse> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(task -> {
            TaskResponse taskResponse = new TaskResponse();
            taskResponse.setId(task.getId());
            taskResponse.setTitle(task.getTitle());
            taskResponse.setDescription(task.getDescription());
            taskResponse.setCompleted(task.isCompleted());
            return taskResponse;
        }).toList();
    }


    public TaskResponse updateTask(String id, TaskRequest request) throws RuntimeException {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        Task updatedTask = taskRepository.save(task);
        return mapResponse(updatedTask);
    }

    public void deleteTask(String id) {
        taskRepository.deleteById(id);
    }
}

