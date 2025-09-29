package com.todo.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class TaskRequest {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;
    private boolean isCompleted;
}
