package com.todo.utils.mappers;

import com.todo.dtos.requests.TaskRequest;
import com.todo.dtos.responses.TaskResponse;
import com.todo.models.Task;

public class TaskMapper {

    public static Task toEntity(TaskRequest dto){
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(dto.isCompleted());
        return task;
    }

    public static TaskResponse toResponse(Task entity){
        TaskResponse response = new TaskResponse();
        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setDescription(entity.getDescription());
        response.setCompleted(entity.isCompleted());
        return response;
    }

    public static TaskResponse  mapResponse(Task entity){
        TaskResponse response = new TaskResponse();
        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setDescription(entity.getDescription());
        response.setCompleted(entity.isCompleted());
        return response;
    }
}
