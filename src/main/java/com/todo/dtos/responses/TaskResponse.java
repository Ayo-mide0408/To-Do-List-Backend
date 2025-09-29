package com.todo.dtos.responses;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class TaskResponse {
    private String id;
    private String title;
    private String description;
    public boolean isCompleted;
}