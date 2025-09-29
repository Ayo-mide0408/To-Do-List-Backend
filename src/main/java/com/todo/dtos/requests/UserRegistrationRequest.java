package com.todo.dtos.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class UserRegistrationRequest {
    private String name;
    private String username;
    private  String email;
    private String password;

}
